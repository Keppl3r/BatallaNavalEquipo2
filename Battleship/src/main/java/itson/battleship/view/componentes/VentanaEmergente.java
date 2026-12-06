package itson.battleship.view.componentes;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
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
 * @author Jonatan Josue Castelo Peraza - 107624
 */
public class VentanaEmergente extends JDialog {

    private boolean aceptado;

    public VentanaEmergente(JFrame padre, String titulo, String mensaje, String textoAceptar, String textoCancelar) {
        super(padre, true);
        aceptado = false;
        setUndecorated(true);
        setSize(420, 213);
        setBackground(new Color(0, 0, 0, 0));

        JPanel contenido = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Estilos.PANEL);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 30, 30);
                g2.setColor(Estilos.BORDE_VENTANA);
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
        lblTitulo.setForeground(Estilos.TEXTO);
        lblTitulo.setBounds(26, 22, 340, 38);
        contenido.add(lblTitulo);

        JLabel lblMensaje = new JLabel("<html>" + mensaje + "</html>");
        lblMensaje.setFont(Estilos.fuente(22f));
        lblMensaje.setForeground(Estilos.TEXTO_SUAVE);
        lblMensaje.setVerticalAlignment(JLabel.TOP);
        lblMensaje.setBounds(26, 70, 369, 56);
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
        lblCerrar.setBounds(376, 26, 20, 20);
        lblCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblCerrar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose();
            }
        });
        contenido.add(lblCerrar);

        BotonRedondeado btnAceptar = new BotonRedondeado(textoAceptar, Estilos.BOTON_GRIS);
        btnAceptar.setBounds(26, 136, 116, 52);
        btnAceptar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                aceptado = true;
                dispose();
            }
        });
        contenido.add(btnAceptar);

        BotonRedondeado btnCancelar = new BotonRedondeado(textoCancelar, Estilos.BOTON_GRIS);
        btnCancelar.setBounds(154, 136, 161, 52);
        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        contenido.add(btnCancelar);

        Point origen = padre.getContentPane().getLocationOnScreen();
        setLocation(origen.x + 198, origen.y + 173);
    }

    public boolean mostrar() {
        setVisible(true);
        return aceptado;
    }
}
