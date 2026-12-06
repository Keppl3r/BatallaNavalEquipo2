package itson.battleship.network;

/**
 * Recibe mensajes del otro equipo en un hilo aparte y se los entrega
 * al componente que corresponda segun el tipo del Mensaje.
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public class Receptor implements Runnable {

    private final IRecepcionDatos recepcion;
    private final IDeserializador deserializador;
    private IReceptorIntencion receptorIntencion;
    private IReceptorCopia receptorCopia;
    private IAvisoDesconexion avisoDesconexion;

    public Receptor(IRecepcionDatos recepcion, IDeserializador deserializador) {
        this.recepcion = recepcion;
        this.deserializador = deserializador;
    }

    public void setReceptorIntencion(IReceptorIntencion receptorIntencion) {
        this.receptorIntencion = receptorIntencion;
    }

    public void setReceptorCopia(IReceptorCopia receptorCopia) {
        this.receptorCopia = receptorCopia;
    }

    public void setAvisoDesconexion(IAvisoDesconexion avisoDesconexion) {
        this.avisoDesconexion = avisoDesconexion;
    }

    public void iniciar() {
        Thread hilo = new Thread(this, "receptor");
        hilo.setDaemon(true);
        hilo.start();
    }

    @Override
    public void run() {
        byte[] datos;
        while ((datos = recepcion.recibir()) != null) {
            Mensaje mensaje = deserializador.deserializar(datos);
            if (Mensaje.ACCION_JUGADOR.equals(mensaje.getTipo()) && receptorIntencion != null) {
                receptorIntencion.recibirIntencion(mensaje);
            } else if (Mensaje.RESULTADO_Y_ESTADO.equals(mensaje.getTipo()) && receptorCopia != null) {
                receptorCopia.recibirCopia(mensaje);
            }
        }
        System.out.println("[red] La conexion con el otro jugador se cerro.");
        if (avisoDesconexion != null) {
            avisoDesconexion.conexionCerrada();
        }
    }
}
