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
        throw new UnsupportedOperationException("El disparo por red pertenece al caso de uso Lanzar disparo");
    }

    @Override
    public void marcarListo(Jugador jugador) {
        Map<String, String> campos = new LinkedHashMap<>();
        campos.put("accion", "LISTO");
        campos.put("jugador", jugador.getNombre());
        enviador.enviarIntencion(new Mensaje(Mensaje.ACCION_JUGADOR, Campos.codificar(campos)));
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
