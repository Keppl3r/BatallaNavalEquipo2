package itson.battleship.peer;

import itson.battleship.controller.IControlador;
import itson.battleship.model.Coordenadas;
import itson.battleship.model.ICopiaPartida;
import itson.battleship.model.Jugador;
import itson.battleship.network.Campos;
import itson.battleship.network.DatosPartida;
import itson.battleship.network.IEnviadorIntencion;
import itson.battleship.network.IReceptorCopia;
import itson.battleship.network.Mensaje;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Controlador del Peer: manda las acciones del jugador al Host y,
 * cuando el Host responde, actualiza la copia de la partida.
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public class ControladorPeer implements IControlador, IReceptorCopia {

    private final ICopiaPartida copia;
    private final IEnviadorIntencion enviador;

    public ControladorPeer(ICopiaPartida copia, IEnviadorIntencion enviador) {
        this.copia = copia;
        this.enviador = enviador;
    }

    @Override
    public void seleccionarDisparo(Coordenadas coord) {
        throw new UnsupportedOperationException(
                "El disparo por red pertenece al caso de uso Lanzar disparo del equipo");
    }

    @Override
    public void abandonarPartida(Jugador jugador) {
        Map<String, String> campos = new LinkedHashMap<>();
        campos.put("accion", "ABANDONAR");
        campos.put("jugador", jugador.getNombre());
        enviador.enviarIntencion(new Mensaje(Mensaje.ACCION_JUGADOR, Campos.codificar(campos)));
    }

    @Override
    public void recibirCopia(Mensaje mensaje) {
        copia.actualizarCopia(DatosPartida.desdeContenido(mensaje.getContenido()));
    }
}
