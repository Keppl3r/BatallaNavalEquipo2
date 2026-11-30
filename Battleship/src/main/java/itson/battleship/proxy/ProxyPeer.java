package itson.battleship.proxy;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class ProxyPeer implements INotificadorRival {

    @Override
    public void notificarInicioPartida() {
        System.out.println("[ProxyPeer] Se aviso al rival que la partida inicio");
    }
}
