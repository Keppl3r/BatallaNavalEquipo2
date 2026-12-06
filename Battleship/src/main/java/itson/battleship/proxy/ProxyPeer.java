package itson.battleship.proxy;

import itson.battleship.controller.IControlador;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.model.Coordenadas;
import itson.battleship.model.Jugador;
import itson.battleship.network.DatosPartida;
import itson.battleship.network.IAvisoDesconexion;
import itson.battleship.network.IEnviadorResultado;
import itson.battleship.network.IPublicadorResultado;
import itson.battleship.network.IReceptorIntencion;
import itson.battleship.network.IntencionJugador;
import itson.battleship.network.Mensaje;
import itson.battleship.network.NaveColocada;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Kevin Adrian Mendoza Moreno - 215752
 *          David Duarte - 228615
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class ProxyPeer implements INotificadorRival, IReceptorIntencion, IEnviadorResultado, IAvisoDesconexion {

    private IPublicadorResultado publicador;
    private Jugador rival;
    private IControlador controlador;
    private DatosPartida ultimosDatos;

    public ProxyPeer(IPublicadorResultado publicador) {
        this.publicador = publicador;
        this.rival = null;
    }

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
        if (IntencionJugador.UNIRSE.equals(intencion.getAccion())) {
            recibirUnirse(intencion);
            return;
        }
        if (rival == null) {
            return;
        }
        if (IntencionJugador.LISTO.equals(intencion.getAccion())) {
            if (rival.getNombre().equals(intencion.getJugador())) {
                controlador.marcarListo(rival);
            }
        } else if (IntencionJugador.DISPARO.equals(intencion.getAccion())) {
            if (ultimosDatos != null && rival.getNombre().equals(ultimosDatos.getJugadorEnTurno())) {
                controlador.seleccionarDisparo(new Coordenadas(intencion.getX(), intencion.getY()));
            }
        } else if (IntencionJugador.CONFIRMAR_TABLERO.equals(intencion.getAccion())) {
            if (rival.getNombre().equals(intencion.getJugador())) {
                recibirTableroRival(intencion);
            }
        } else if (IntencionJugador.ABANDONAR.equals(intencion.getAccion())) {
            if (rival.getNombre().equals(intencion.getJugador())) {
                controlador.abandonarPartida(rival);
            }
        } else if (IntencionJugador.PERFIL.equals(intencion.getAccion())) {
            controlador.cambiarNombre(rival, intencion.getJugador());
        } else {
            System.out.println("[proxyPeer] Accion no soportada: " + intencion.getAccion());
        }
    }

    private void recibirUnirse(IntencionJugador intencion) {
        Jugador candidato = new Jugador(intencion.getJugador(), null);
        controlador.unirsePartida(candidato, intencion.getCodigo());
        if (rival == null && ultimosDatos != null && candidato.getNombre().equals(ultimosDatos.getJugador2())) {
            rival = candidato;
        }
    }

    private void recibirTableroRival(IntencionJugador intencion) {
        controlador.limpiarTablero(rival);
        for (NaveColocada nave : intencion.getNaves()) {
            controlador.colocarNave(rival, nave.getTipo(), nave.getOrientacion(), nave.getPosicion());
        }
        controlador.confirmarTablero(rival);
    }

    @Override
    public void conexionCerrada() {
        if (rival == null) {
            return;
        }
        controlador.abandonarPartida(rival);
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
        enviarResultado(ultimosDatos.conEstado(EstadoPartida.ESPERANDO_TABLEROS));
    }
}
