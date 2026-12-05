package itson.battleship.proxy;

import itson.battleship.controller.IControlador;
import itson.battleship.model.Jugador;
import itson.battleship.network.Campos;
import itson.battleship.network.DatosPartida;
import itson.battleship.network.IEnviadorResultado;
import itson.battleship.network.IPublicadorResultado;
import itson.battleship.network.IReceptorIntencion;
import itson.battleship.network.Mensaje;
import java.util.Map;

/**
 * Representa al Jugador 2 (Peer) dentro del Host: traduce lo que llega por la red
 * en llamadas al controlador, igual que lo haria la vista local, y publica
 * los resultados que el controlador le entrega.
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public class ProxyPeer implements IReceptorIntencion, IEnviadorResultado {

    private final IPublicadorResultado publicador;
    private final Jugador jugadorRemoto;
    private IControlador controlador;

    public ProxyPeer(IPublicadorResultado publicador, Jugador jugadorRemoto) {
        this.publicador = publicador;
        this.jugadorRemoto = jugadorRemoto;
    }

    public void setControlador(IControlador controlador) {
        this.controlador = controlador;
    }

    @Override
    public void recibirIntencion(Mensaje mensaje) {
        Map<String, String> campos = Campos.decodificar(mensaje.getContenido());
        String accion = campos.get("accion");
        if ("ABANDONAR".equals(accion)) {
            controlador.abandonarPartida(jugadorRemoto);
        } else {
            System.out.println("[proxyPeer] Accion no soportada: " + accion);
        }
    }

    @Override
    public void enviarResultado(DatosPartida datos) {
        publicador.publicarResultado(new Mensaje(Mensaje.RESULTADO_Y_ESTADO, datos.aContenido()));
    }
}
