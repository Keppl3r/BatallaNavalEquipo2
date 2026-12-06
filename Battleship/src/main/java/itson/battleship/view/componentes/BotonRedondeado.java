package itson.battleship.view.componentes;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;

/**
 *
 * @author Jonatan Josue Castelo Peraza - 107624
 */
public class BotonRedondeado extends JButton {

    private Color fondo;
    private boolean encima;

    public BotonRedondeado(String texto, Color fondo) {
        super(texto);
        this.fondo = fondo;
        this.encima = false;
        setFont(Estilos.fuente(24f));
        setForeground(Estilos.TEXTO);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                encima = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                encima = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        Color color = fondo;
        if (getModel().isPressed()) {
            color = fondo.darker();
        } else if (encima) {
            color = fondo.brighter();
        }
        g2.setColor(color);
        g2.fillRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 40, 40);
        g2.setColor(Estilos.BORDE);
        g2.setStroke(new BasicStroke(1.2f));
        g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 40, 40);

        g2.setFont(getFont());
        g2.setColor(getForeground());
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(getText())) / 2;
        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(getText(), x, y);
        g2.dispose();
    }
}
