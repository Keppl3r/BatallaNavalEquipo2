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
 * @author Jonatan Josue Castelo Peraza - 107624
 */
public class ControladorPeer implements IControlador, IReceptorCopia {

    private ICopiaPartida copia;
    private IEnviadorIntencion enviador;

    public ControladorPeer(ICopiaPartida copia, IEnviadorIntencion enviador) {
        this.copia = copia;
        this.enviador = enviador;
    }

    @Override
    public void crearPartida(Jugador host) {
        throw new UnsupportedOperationException("El peer se une a la partida, no la crea");
    }

    @Override
    public void unirsePartida(Jugador rival, String codigo) {
        Map<String, String> campos = new LinkedHashMap<>();
        campos.put("accion", "UNIRSE");
        campos.put("jugador", rival.getNombre());
        campos.put("codigo", codigo);
        enviador.enviarIntencion(new Mensaje(Mensaje.ACCION_JUGADOR, Campos.codificar(campos)));
    }

    @Override
    public void seleccionarDisparo(Coordenadas coord) {
        throw new UnsupportedOperationException("El disparo por red pertenece al caso de uso Lanzar disparo");
    }

    @Override
    public void recibirCopia(Mensaje mensaje) {
        copia.actualizarCopia(DatosPartida.desdeContenido(mensaje.getContenido()));
    }
}
