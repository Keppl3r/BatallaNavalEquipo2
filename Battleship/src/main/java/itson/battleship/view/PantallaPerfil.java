package itson.battleship.view;

import itson.battleship.controller.IControladorPerfil;
import itson.battleship.enums.ColorJugador;
import itson.battleship.model.IModeloPerfil;
import itson.battleship.observer.Observador;
import java.util.Scanner;

/**
 * Pantalla "Perfil" en consola: pide el nombre, muestra los 4 colores y pide uno.
 */
public class PantallaPerfil implements Observador {

    private IControladorPerfil controlador;
    private IModeloPerfil modelo;
    private Scanner scanner;

    public PantallaPerfil(IControladorPerfil controlador, IModeloPerfil modelo, Scanner scanner) {
        this.controlador = controlador;
        this.modelo = modelo;
        this.scanner = scanner;
    }

    public void iniciar() {
        System.out.println("=== Personaliza tu perfil ===");
        pedirNombre();
        pedirColor();
        controlador.continuar();
    }

    private void pedirNombre() {
        while (!modelo.haElegidoNombre()) {
            System.out.print("Nombre: ");
            controlador.cambiarNombre(leerLinea());
        }
        System.out.println("Nombre elegido: " + modelo.obtenerNombreJugador());
    }

    private void pedirColor() {
        System.out.println("Colores disponibles:");
        ColorJugador[] colores = ColorJugador.values();
        for (int i = 0; i < colores.length; i++) {
            System.out.println("  " + (i + 1) + ". " + colores[i]);
        }
        while (!modelo.haElegidoColor()) {
            System.out.print("Color (1-" + colores.length + "): ");
            controlador.seleccionarColor(convertirColor(leerLinea()));
        }
        System.out.println("Color elegido: " + modelo.obtenerColor());
    }

    /** Acepta el numero de la lista o el nombre del color; si no coincide devuelve null. */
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

    private String leerLinea() {
        if (!scanner.hasNextLine()) {
            System.exit(0);
        }
        return scanner.nextLine();
    }

    @Override
    public void actualizarPantalla() {
        if (modelo.hayNombreInvalido()) {
            System.out.println("El nombre no puede estar vacio. Escribe otro");
        }
        if (modelo.hayColorInvalido()) {
            System.out.println("Color invalido. Elige un numero de la lista o escribe el nombre del color");
        }
    }
}
