package itson.battleship.view;

import itson.battleship.controller.IControlador;
import itson.battleship.enums.ColorJugador;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.observer.Observador;
import java.util.Scanner;
import javax.swing.SwingUtilities;

/**
 *
 * @author David Duarte - 228615
 */
public class PantallaPerfil implements Observador {

    private IControlador controlador;
    private IModel modelo;
    private Jugador jugador;
    private Scanner scanner;
    private PantallaLobby pantallaLobby;
    private volatile boolean enLobby;
    private boolean avisoPendiente;
    private boolean coloresMostrados;

    public PantallaPerfil(IControlador controlador, IModel modelo, Jugador jugador, Scanner scanner) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.jugador = jugador;
        this.scanner = scanner;
        this.enLobby = false;
        this.avisoPendiente = false;
        this.coloresMostrados = false;
    }

    public void setPantallaLobby(PantallaLobby pantallaLobby) {
        this.pantallaLobby = pantallaLobby;
    }

    public void iniciar() {
        System.out.println("=== Personaliza tu perfil ===");
        mostrarSiguientePaso();
        Thread lector = new Thread(new Runnable() {
            @Override
            public void run() {
                leerConsola();
            }
        }, "consola-perfil");
        lector.setDaemon(true);
        lector.start();
    }

    private void leerConsola() {
        while (!enLobby && scanner.hasNextLine()) {
            final String linea = scanner.nextLine();
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    procesarLinea(linea);
                }
            });
        }
    }

    private void procesarLinea(String linea) {
        if (enLobby) {
            return;
        }
        avisoPendiente = true;
        if (!modelo.haElegidoNombre(jugador)) {
            ingresarNombre(linea);
        } else if (!modelo.haElegidoColor(jugador)) {
            elegirColor(linea);
        }
        if (!enLobby) {
            mostrarSiguientePaso();
        }
    }

    public void ingresarNombre(String nombre) {
        controlador.cambiarNombre(jugador, nombre);
        if (modelo.haElegidoNombre(jugador)) {
            System.out.println("Nombre elegido: " + jugador.getNombre());
        }
    }

    public void elegirColor(String texto) {
        controlador.seleccionarColor(jugador, convertirColor(texto));
        if (modelo.haElegidoColor(jugador)) {
            System.out.println("Color elegido: " + jugador.getColor());
            continuar();
        }
    }

    public void continuar() {
        controlador.confirmarPerfil(jugador);
    }

    private void mostrarSiguientePaso() {
        if (!modelo.haElegidoNombre(jugador)) {
            System.out.print("Nombre: ");
        } else if (!modelo.haElegidoColor(jugador)) {
            if (!coloresMostrados) {
                coloresMostrados = true;
                System.out.println("Colores disponibles:");
                ColorJugador[] colores = ColorJugador.values();
                for (int i = 0; i < colores.length; i++) {
                    System.out.println("  " + (i + 1) + ". " + colores[i]);
                }
            }
            System.out.print("Color (1-" + ColorJugador.values().length + "): ");
        }
    }

    private ColorJugador convertirColor(String texto) {
        String limpio = texto.trim();
        ColorJugador[] colores = ColorJugador.values();
        try {
            int numero = Integer.parseInt(limpio);
            if (numero >= 1 && numero <= colores.length) {
                return colores[numero - 1];
            }
            return null;
        } catch (NumberFormatException e) {
            for (ColorJugador color : colores) {
                if (color.name().equalsIgnoreCase(limpio)) {
                    return color;
                }
            }
            return null;
        }
    }

    @Override
    public void actualizar() {
        if (enLobby) {
            return;
        }
        if (modelo.perfilConfirmado(jugador)) {
            enLobby = true;
            mostrarLobby();
            return;
        }
        if (!avisoPendiente) {
            return;
        }
        avisoPendiente = false;
        if (modelo.hayNombreInvalido(jugador)) {
            System.out.println("El nombre no puede estar vacio. Escribe otro");
        }
        if (modelo.hayColorInvalido(jugador)) {
            System.out.println("Color invalido. Elige un numero de la lista o escribe el nombre del color");
        }
    }

    private void mostrarLobby() {
        System.out.println("Perfil listo: " + jugador.getNombre() + " (" + jugador.getColor() + ")");
        System.out.println("Entrando al lobby...");
        if (pantallaLobby != null) {
            pantallaLobby.setLocationRelativeTo(null);
            pantallaLobby.iniciar();
        }
    }
}
