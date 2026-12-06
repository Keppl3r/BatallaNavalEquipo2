package itson.battleship.network;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Maneja el socket TCP con el otro equipo. Cada mensaje viaja como
 * [4 bytes con la longitud][bytes del mensaje].
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public class Conexion implements IEnvioDatos, IRecepcionDatos {

    private final Socket socket;
    private final DataInputStream entrada;
    private final DataOutputStream salida;

    private Conexion(Socket socket) throws IOException {
        this.socket = socket;
        this.entrada = new DataInputStream(socket.getInputStream());
        this.salida = new DataOutputStream(socket.getOutputStream());
    }

    /** El Host abre el puerto y espera a que el Peer se conecte. */
    public static Conexion esperarPeer(int puerto) throws IOException {
        try (ServerSocket servidor = new ServerSocket(puerto)) {
            return new Conexion(servidor.accept());
        }
    }

    public static Conexion esperarPeer(ServerSocket servidor) throws IOException {
        return new Conexion(servidor.accept());
    }

    /** El Peer se conecta al Host. */
    public static Conexion conectarAHost(String ip, int puerto) throws IOException {
        return new Conexion(new Socket(ip, puerto));
    }

    @Override
    public synchronized void enviar(byte[] datos) {
        try {
            salida.writeInt(datos.length);
            salida.write(datos);
            salida.flush();
        } catch (IOException e) {
            System.out.println("No se pudo enviar el mensaje: " + e.getMessage());
        }
    }

    @Override
    public byte[] recibir() {
        try {
            int longitud = entrada.readInt();
            byte[] datos = new byte[longitud];
            entrada.readFully(datos);
            return datos;
        } catch (EOFException e) {
            return null;
        } catch (IOException e) {
            return null;
        }
    }

    public void cerrar() {
        try {
            socket.close();
        } catch (IOException e) {
            // ya estaba cerrada
        }
    }
}
