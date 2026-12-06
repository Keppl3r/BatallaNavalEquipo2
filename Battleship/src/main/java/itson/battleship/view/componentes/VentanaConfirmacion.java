package itson.battleship.view.componentes;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class VentanaConfirmacion extends JDialog {

    private static final Color TITULO = new Color(248, 113, 113);
    private static final Color BORDE = new Color(185, 28, 28);

    private boolean aceptada;

    public VentanaConfirmacion(JFrame padre, String titulo, String mensaje, String textoAceptar) {
        this(padre, titulo, mensaje, textoAceptar, true);
    }

    public VentanaConfirmacion(JFrame padre, String titulo, String mensaje, String textoAceptar, boolean peligro) {
        super(padre, true);
        aceptada = false;
        setUndecorated(true);
        setSize(440, 215);
        setBackground(new Color(0, 0, 0, 0));

        final Color colorBorde;
        Color colorTitulo;
        Color colorBoton;
        if (peligro) {
            colorBorde = BORDE;
            colorTitulo = TITULO;
            colorBoton = Estilos.BOTON_ROJO;
        } else {
            colorBorde = Estilos.BORDE_VENTANA;
            colorTitulo = Estilos.TEXTO;
            colorBoton = Estilos.BOTON_GRIS;
        }

        JPanel contenido = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Estilos.PANEL);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30);
                g2.setColor(colorBorde);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 30, 30);
                g2.dispose();
            }
        };
        contenido.setLayout(null);
        contenido.setOpaque(false);
        setContentPane(contenido);

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(Estilos.fuente(28f));
        lblTitulo.setForeground(colorTitulo);
        lblTitulo.setBounds(26, 20, 340, 44);
        contenido.add(lblTitulo);

        JLabel lblMensaje = new JLabel("<html>" + mensaje + "</html>");
        lblMensaje.setFont(Estilos.fuente(20f));
        lblMensaje.setForeground(Estilos.TEXTO_SUAVE);
        lblMensaje.setVerticalAlignment(JLabel.TOP);
        lblMensaje.setBounds(26, 68, 390, 60);
        contenido.add(lblMensaje);

        JLabel lblCerrar = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Estilos.ICONO);
                g2.setStroke(new BasicStroke(1.7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawLine(5, 5, 15, 15);
                g2.drawLine(15, 5, 5, 15);
                g2.dispose();
            }
        };
        lblCerrar.setBounds(396, 26, 20, 20);
        lblCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblCerrar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
            }
        });
        contenido.add(lblCerrar);

        BotonRedondeado btnAceptar = new BotonRedondeado(textoAceptar, colorBoton);
        btnAceptar.setFont(Estilos.fuente(22f));
        btnAceptar.setBounds(26, 140, 180, 52);
        btnAceptar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                aceptada = true;
                dispose();
            }
        });
        contenido.add(btnAceptar);

        BotonRedondeado btnCancelar = new BotonRedondeado("CANCELAR", Estilos.BOTON_GRIS);
        btnCancelar.setFont(Estilos.fuente(22f));
        btnCancelar.setBounds(220, 140, 170, 52);
        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        contenido.add(btnCancelar);
    }

    public void mostrar() {
        setVisible(true);
    }

    public boolean fueAceptada() {
        return aceptada;
    }
}
