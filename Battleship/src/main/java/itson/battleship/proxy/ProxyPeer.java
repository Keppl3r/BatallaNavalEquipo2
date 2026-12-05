package itson.battleship.proxy;

import itson.battleship.controller.IControlador;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.model.Tablero;
import itson.battleship.network.Campos;
import itson.battleship.network.DatosPartida;
import itson.battleship.network.IEnviadorResultado;
import itson.battleship.network.IPublicadorResultado;
import itson.battleship.network.IReceptorIntencion;
import itson.battleship.network.Mensaje;
import itson.battleship.observer.Observador;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Jonatan Josue Castelo Peraza - 107624
 */
public class ProxyPeer implements IReceptorIntencion, IEnviadorResultado, Observador {

    private IPublicadorResultado publicador;
    private IModel modelo;
    private IControlador controlador;

    public ProxyPeer(IPublicadorResultado publicador, IModel modelo) {
        this.publicador = publicador;
        this.modelo = modelo;
    }

    public void setControlador(IControlador controlador) {
        this.controlador = controlador;
    }

    @Override
    public void recibirIntencion(Mensaje mensaje) {
        Map<String, String> campos = Campos.decodificar(mensaje.getContenido());
        String accion = campos.get("accion");
        if ("UNIRSE".equals(accion)) {
            Jugador rival = new Jugador(campos.get("jugador"), null, new Tablero(10, 10));
            controlador.unirsePartida(rival, campos.get("codigo"));
        } else {
            System.out.println("[proxyPeer] Accion no soportada: " + accion);
        }
    }

    @Override
    public void actualizar() {
        List<String> nombres = new ArrayList<>();
        for (Jugador jugador : modelo.obtenerJugadores()) {
            nombres.add(jugador.getNombre());
        }
        enviarResultado(new DatosPartida(modelo.obtenerEstadoPartida(), modelo.obtenerCodigo(),
                modelo.hayCodigoInvalido(), modelo.hayPartidaLlena(), nombres));
    }

    @Override
    public void enviarResultado(DatosPartida datos) {
        publicador.publicarResultado(new Mensaje(Mensaje.RESULTADO_Y_ESTADO, datos.aContenido()));
    }
}
