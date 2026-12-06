package itson.battleship.proxy;

import itson.battleship.controller.IControlador;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.model.Jugador;
import itson.battleship.network.DatosPartida;
import itson.battleship.network.IEnviadorResultado;
import itson.battleship.network.IPublicadorResultado;
import itson.battleship.network.IReceptorIntencion;
import itson.battleship.network.IntencionJugador;
import itson.battleship.network.Mensaje;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class ProxyPeer implements INotificadorRival, IReceptorIntencion, IEnviadorResultado {

    private IPublicadorResultado publicador;
    private Jugador rival;
    private IControlador controlador;
    private DatosPartida ultimosDatos;

    public ProxyPeer(IPublicadorResultado publicador, Jugador rival) {
        this.publicador = publicador;
        this.rival = rival;
    }

    public void setControlador(IControlador controlador) {
        this.controlador = controlador;
    }

    @Override
    public void recibirIntencion(Mensaje mensaje) {
        IntencionJugador intencion = IntencionJugador.desdeContenido(mensaje.getContenido());
        if (!IntencionJugador.LISTO.equals(intencion.getAccion())) {
            System.out.println("[proxyPeer] Accion no soportada: " + intencion.getAccion());
            return;
        }
        if (rival.getNombre().equals(intencion.getJugador())) {
            controlador.marcarListo(rival);
        }
    }

    @Override
    public void enviarResultado(DatosPartida datos) {
        ultimosDatos = datos;
        publicador.publicarResultado(new Mensaje(Mensaje.RESULTADO_Y_ESTADO, datos.aContenido()));
    }

    @Override
    public void notificarInicioPartida() {
        if (ultimosDatos == null) {
            return;
        }
        enviarResultado(new DatosPartida(EstadoPartida.ESPERANDO_TABLEROS, ultimosDatos.getCodigo(),
                ultimosDatos.getJugadores(), ultimosDatos.getListos()));
    }
}
