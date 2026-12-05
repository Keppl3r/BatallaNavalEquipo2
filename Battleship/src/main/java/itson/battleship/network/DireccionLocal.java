package itson.battleship.network;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class DireccionLocal {

    public static final int PUERTO = 4000;

    public static String obtenerIp() {
        try {
            Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
            while (interfaces.hasMoreElements()) {
                NetworkInterface red = interfaces.nextElement();
                if (!red.isUp() || red.isLoopback() || red.isVirtual()) {
                    continue;
                }
                Enumeration<InetAddress> direcciones = red.getInetAddresses();
                while (direcciones.hasMoreElements()) {
                    InetAddress direccion = direcciones.nextElement();
                    if (direccion instanceof Inet4Address && direccion.isSiteLocalAddress()) {
                        return direccion.getHostAddress();
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("No se pudo obtener la IP local: " + e.getMessage());
        }
        return "127.0.0.1";
    }
}
