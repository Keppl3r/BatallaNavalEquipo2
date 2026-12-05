package itson.battleship.network;

/**
 * Envia mensajes al otro equipo: el Host publica resultados y el Peer envia intenciones.
 *
 * @author Luis Francisco Salido Varela - 187523
 */
public class Emisor implements IPublicadorResultado, IEnviadorIntencion {

    private final ISerializador serializador;
    private final IEnvioDatos envio;

    public Emisor(ISerializador serializador, IEnvioDatos envio) {
        this.serializador = serializador;
        this.envio = envio;
    }

    @Override
    public void publicarResultado(Mensaje mensaje) {
        envio.enviar(serializador.serializar(mensaje));
    }

    @Override
    public void enviarIntencion(Mensaje mensaje) {
        envio.enviar(serializador.serializar(mensaje));
    }
}
