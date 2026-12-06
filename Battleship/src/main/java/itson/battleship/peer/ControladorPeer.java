package itson.battleship.peer;

import itson.battleship.controller.IControlador;
import itson.battleship.model.Coordenadas;
import itson.battleship.model.ICopiaPartida;
import itson.battleship.model.Jugador;
import itson.battleship.network.DatosPartida;
import itson.battleship.network.IEnviadorIntencion;
import itson.battleship.network.IReceptorCopia;
import itson.battleship.network.IntencionJugador;
import itson.battleship.network.Mensaje;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class ControladorPeer implements IControlador, IReceptorCopia {

    private ICopiaPartida copia;
    private IEnviadorIntencion enviador;

    public ControladorPeer(ICopiaPartida copia, IEnviadorIntencion enviador) {
        this.copia = copia;
        this.enviador = enviador;
    }

    @Override
    public void seleccionarDisparo(Coordenadas coord) {
        if (!copia.validarDisparo(coord)) {
            return;
        }
        IntencionJugador intencion = IntencionJugador.disparo(coord.getX(), coord.getY());
        enviador.enviarIntencion(new Mensaje(Mensaje.ACCION_JUGADOR, intencion.aContenido()));
    }

    @Override
    public void marcarListo(Jugador jugador) {
        IntencionJugador intencion = IntencionJugador.listo(jugador.getNombre());
        enviador.enviarIntencion(new Mensaje(Mensaje.ACCION_JUGADOR, intencion.aContenido()));
    }

    @Override
    public void iniciarPartida() {
        throw new UnsupportedOperationException("Solo el host puede iniciar la partida");
    }

    @Override
    public void recibirCopia(Mensaje mensaje) {
        copia.actualizarCopia(DatosPartida.desdeContenido(mensaje.getContenido()));
    }
}
