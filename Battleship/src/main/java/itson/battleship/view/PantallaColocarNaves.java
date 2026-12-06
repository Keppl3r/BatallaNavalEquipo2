package itson.battleship.view;

import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.view.componentes.Estilos;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class PantallaColocarNaves extends JFrame {

    private IModel modelo;
    private Jugador jugador;

    public PantallaColocarNaves(IModel modelo, Jugador jugador) {
        this.modelo = modelo;
        this.jugador = jugador;
        initComponents();
    }

    private void initComponents() {
        setTitle("Battleship");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel fondo = new JPanel();
        fondo.setLayout(null);
        fondo.setBackground(Estilos.FONDO);
        fondo.setPreferredSize(new Dimension(Estilos.ANCHO, Estilos.ALTO));
        setContentPane(fondo);

        JLabel lblTitulo = new JLabel("COLOCAR NAVES");
        lblTitulo.setFont(Estilos.fuente(36f));
        lblTitulo.setForeground(Estilos.TEXTO);
        lblTitulo.setBounds(55, 36, 450, 54);
        fondo.add(lblTitulo);

        JLabel lblJugador = new JLabel(jugador.getNombre());
        lblJugador.setFont(Estilos.fuente(20f));
        lblJugador.setForeground(Estilos.TEXTO_SUAVE);
        lblJugador.setHorizontalAlignment(JLabel.RIGHT);
        lblJugador.setBounds(480, 52, 280, 30);
        fondo.add(lblJugador);
        pack();
    }
}
