package itson.battleship.view.componentes;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class EtiquetaEstado extends JPanel {

    private String texto;
    private Color color;

    public EtiquetaEstado() {
        this.texto = "";
        this.color = Estilos.TEXTO;
        setOpaque(false);
    }

    public void mostrar(String texto, Color color) {
        this.texto = texto;
        this.color = color;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(Estilos.FONDO);
        g2.fillRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 30, 30);
        g2.setColor(color);
        g2.setStroke(new BasicStroke(1.2f));
        g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 30, 30);
        g2.setFont(Estilos.fuente(18f));
        FontMetrics fm = g2.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(texto)) / 2;
        int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(texto, x, y);
        g2.dispose();
    }
}
