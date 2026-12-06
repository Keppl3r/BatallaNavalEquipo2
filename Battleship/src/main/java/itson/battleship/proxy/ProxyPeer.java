package itson.battleship.proxy;

import itson.battleship.controller.IControlador;
import itson.battleship.model.Coordenadas;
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
    private String nombreRival;
    private IControlador controlador;
    private DatosPartida ultimosDatos;

    public ProxyPeer(IPublicadorResultado publicador, String nombreRival) {
        this.publicador = publicador;
        this.nombreRival = nombreRival;
    }

    public void setControlador(IControlador controlador) {
        this.controlador = controlador;
    }

    @Override
    public void recibirIntencion(Mensaje mensaje) {
        IntencionJugador intencion = IntencionJugador.desdeContenido(mensaje.getContenido());
        if (!IntencionJugador.DISPARO.equals(intencion.getAccion())) {
            System.out.println("[proxyPeer] Accion no soportada: " + intencion.getAccion());
            return;
        }
        if (ultimosDatos == null || !nombreRival.equals(ultimosDatos.getJugadorEnTurno())) {
            return;
        }
        controlador.seleccionarDisparo(new Coordenadas(intencion.getX(), intencion.getY()));
    }

    @Override
    public void enviarResultado(DatosPartida datos) {
        ultimosDatos = datos;
        publicador.publicarResultado(new Mensaje(Mensaje.RESULTADO_Y_ESTADO, datos.aContenido()));
    }
}
