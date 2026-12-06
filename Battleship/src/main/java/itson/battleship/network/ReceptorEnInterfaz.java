package itson.battleship.network;

import javax.swing.SwingUtilities;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class ReceptorEnInterfaz implements IReceptorIntencion, IReceptorCopia {

    private IReceptorIntencion destinoIntencion;
    private IReceptorCopia destinoCopia;

    public ReceptorEnInterfaz(IReceptorIntencion destinoIntencion) {
        this.destinoIntencion = destinoIntencion;
    }

    public ReceptorEnInterfaz(IReceptorCopia destinoCopia) {
        this.destinoCopia = destinoCopia;
    }

    @Override
    public void recibirIntencion(final Mensaje mensaje) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                destinoIntencion.recibirIntencion(mensaje);
            }
        });
    }

    @Override
    public void recibirCopia(final Mensaje mensaje) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                destinoCopia.recibirCopia(mensaje);
            }
        });
    }
}
