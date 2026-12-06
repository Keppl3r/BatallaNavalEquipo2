package itson.battleship.network;

import javax.swing.SwingUtilities;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class ReceptorEnInterfaz implements IReceptorIntencion, IReceptorCopia, IAvisoDesconexion {

    private IReceptorIntencion destinoIntencion;
    private IReceptorCopia destinoCopia;
    private IAvisoDesconexion destinoAviso;

    public ReceptorEnInterfaz(IReceptorIntencion destinoIntencion) {
        this.destinoIntencion = destinoIntencion;
    }

    public ReceptorEnInterfaz(IReceptorCopia destinoCopia) {
        this.destinoCopia = destinoCopia;
    }

    public ReceptorEnInterfaz(IReceptorIntencion destinoIntencion, IAvisoDesconexion destinoAviso) {
        this.destinoIntencion = destinoIntencion;
        this.destinoAviso = destinoAviso;
    }

    public ReceptorEnInterfaz(IReceptorCopia destinoCopia, IAvisoDesconexion destinoAviso) {
        this.destinoCopia = destinoCopia;
        this.destinoAviso = destinoAviso;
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

    @Override
    public void conexionCerrada() {
        if (destinoAviso == null) {
            return;
        }
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                destinoAviso.conexionCerrada();
            }
        });
    }
}
