package itson.battleship.view;

import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.view.componentes.Estilos;
import itson.battleship.view.componentes.PanelRedondeado;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author Jonatan Josue Castelo Peraza - 107624
 */
public class PantallaPersonalizarFlota extends JFrame {

    private IModel modelo;
    private Jugador jugador;
    private JLabel lblCodigo;
    private String ip;

    public PantallaPersonalizarFlota(IModel modelo, Jugador jugador) {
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

        JLabel lblTitulo = new JLabel("PERSONALIZAR FLOTA");
        lblTitulo.setFont(Estilos.fuente(36f));
        lblTitulo.setForeground(Estilos.TEXTO);
        lblTitulo.setBounds(55, 40, 450, 46);
        fondo.add(lblTitulo);

        lblCodigo = new JLabel(" ");
        lblCodigo.setFont(Estilos.fuente(20f));
        lblCodigo.setForeground(Estilos.TEXTO_SUAVE);
        lblCodigo.setBounds(380, 48, 400, 30);
        lblCodigo.setHorizontalAlignment(JLabel.RIGHT);
        fondo.add(lblCodigo);

        PanelRedondeado panel = new PanelRedondeado();
        panel.setBounds(21, 97, 777, 444);
        fondo.add(panel);
        pack();
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    @Override
    public void setVisible(boolean visible) {
        if (visible) {
            if (ip != null) {
                lblCodigo.setText("IP: " + ip + "   CODIGO: " + modelo.obtenerCodigo());
            } else {
                lblCodigo.setText("CODIGO: " + modelo.obtenerCodigo());
            }
        }
        super.setVisible(visible);
    }
}
