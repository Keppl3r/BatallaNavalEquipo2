package itson.battleship.proxy;

import itson.battleship.controller.IControlador;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.model.Jugador;
import itson.battleship.network.Campos;
import itson.battleship.network.DatosPartida;
import itson.battleship.network.IEnviadorResultado;
import itson.battleship.network.IPublicadorResultado;
import itson.battleship.network.IReceptorIntencion;
import itson.battleship.network.Mensaje;
import java.util.Map;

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
        Map<String, String> campos = Campos.decodificar(mensaje.getContenido());
        String accion = campos.get("accion");
        if (!"LISTO".equals(accion)) {
            System.out.println("[proxyPeer] Accion no soportada: " + accion);
            return;
        }
        if (rival.getNombre().equals(campos.get("jugador"))) {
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
