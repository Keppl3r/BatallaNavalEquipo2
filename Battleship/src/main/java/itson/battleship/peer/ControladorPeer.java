package itson.battleship.peer;

import itson.battleship.controller.IControlador;
import itson.battleship.dto.IntencionJugador;
import itson.battleship.dto.NaveColocada;
import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.OrientacionNave;
import itson.battleship.enums.ResultadoColocacion;
import itson.battleship.model.Barco;
import itson.battleship.model.Coordenadas;
import itson.battleship.model.Crucero;
import itson.battleship.model.ICopiaPartida;
import itson.battleship.model.Jugador;
import itson.battleship.model.Nave;
import itson.battleship.model.PortaAviones;
import itson.battleship.model.Submarino;
import itson.battleship.network.IAvisoDesconexion;
import itson.battleship.network.IEnviadorIntencion;
import itson.battleship.network.IReceptorCopia;
import itson.battleship.network.Mensaje;
import itson.battleship.network.TraductorMensaje;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Kevin Adrian Mendoza Moreno - 215752
 *          David Duarte - 228615
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class ControladorPeer implements IControlador, IReceptorCopia, IAvisoDesconexion {

    private ICopiaPartida copia;
    private IEnviadorIntencion enviador;

    public ControladorPeer(ICopiaPartida copia, IEnviadorIntencion enviador) {
        this.copia = copia;
        this.enviador = enviador;
    }

    @Override
    public void crearPartida(Jugador host) {
        throw new UnsupportedOperationException("Solo el host puede crear la partida");
    }

    @Override
    public void unirsePartida(Jugador rival, String codigo) {
        IntencionJugador intencion = IntencionJugador.unirse(rival.getNombre(), codigo);
        enviador.enviarIntencion(new Mensaje(Mensaje.ACCION_JUGADOR, TraductorMensaje.codificarIntencion(intencion)));
    }

    @Override
    public void seleccionarDisparo(Coordenadas coord) {
        if (!copia.validarDisparo(coord)) {
            return;
        }
        IntencionJugador intencion = IntencionJugador.disparo(coord.getX(), coord.getY());
        enviador.enviarIntencion(new Mensaje(Mensaje.ACCION_JUGADOR, TraductorMensaje.codificarIntencion(intencion)));
    }

    @Override
    public void marcarListo(Jugador jugador) {
        IntencionJugador intencion = IntencionJugador.listo(jugador.getNombre());
        enviador.enviarIntencion(new Mensaje(Mensaje.ACCION_JUGADOR, TraductorMensaje.codificarIntencion(intencion)));
    }

    @Override
    public void iniciarPartida() {
        throw new UnsupportedOperationException("Solo el host puede iniciar la partida");
    }

    @Override
    public ResultadoColocacion colocarNave(Jugador jugador, String tipo, OrientacionNave orientacion, Coordenadas coord) {
        return copia.colocarNave(jugador, crearNave(tipo, orientacion), coord);
    }

    @Override
    public void limpiarTablero(Jugador jugador) {
        copia.limpiarTablero(jugador);
    }

    @Override
    public void confirmarTablero(Jugador jugador) {
        if (!copia.confirmarTablero(jugador)) {
            return;
        }
        List<NaveColocada> naves = new ArrayList<>();
        for (Nave nave : copia.obtenerFlota()) {
            naves.add(new NaveColocada(nave.getTipo(), nave.getOrientacion(),
                    nave.getPosicion().getX(), nave.getPosicion().getY()));
        }
        IntencionJugador intencion = IntencionJugador.confirmarTablero(jugador.getNombre(), naves);
        enviador.enviarIntencion(new Mensaje(Mensaje.ACCION_JUGADOR, TraductorMensaje.codificarIntencion(intencion)));
    }

    @Override
    public void cambiarNombre(Jugador jugador, String nombre) {
        copia.cambiarNombre(jugador, nombre);
    }

    @Override
    public void seleccionarColor(Jugador jugador, ColorJugador color) {
        copia.seleccionarColor(jugador, color);
    }

    @Override
    public void confirmarPerfil(Jugador jugador) {
        if (!copia.confirmarPerfil(jugador)) {
            return;
        }
        IntencionJugador intencion = IntencionJugador.perfil(jugador.getNombre());
        enviador.enviarIntencion(new Mensaje(Mensaje.ACCION_JUGADOR, TraductorMensaje.codificarIntencion(intencion)));
    }

    @Override
    public void abandonarPartida(Jugador jugador) {
        IntencionJugador intencion = IntencionJugador.abandonar(jugador.getNombre());
        enviador.enviarIntencion(new Mensaje(Mensaje.ACCION_JUGADOR, TraductorMensaje.codificarIntencion(intencion)));
    }

    @Override
    public void conexionCerrada() {
        copia.registrarAbandonoRival();
    }

    @Override
    public void recibirCopia(Mensaje mensaje) {
        copia.actualizarCopia(TraductorMensaje.decodificarDatos(mensaje.getContenido()));
    }

    private Nave crearNave(String tipo, OrientacionNave orientacion) {
        switch (tipo) {
            case "PortaAviones":
                return new PortaAviones(orientacion);
            case "Crucero":
                return new Crucero(orientacion);
            case "Submarino":
                return new Submarino(orientacion);
            default:
                return new Barco(orientacion);
        }
    }
}
