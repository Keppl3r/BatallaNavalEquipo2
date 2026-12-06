package itson.battleship.view.componentes;

import itson.battleship.enums.ColorJugador;
import java.awt.BasicStroke;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JButton;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class BotonColor extends JButton {

    private ColorJugador color;
    private boolean seleccionado;

    public BotonColor(ColorJugador color) {
        this.color = color;
        this.seleccionado = false;
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public ColorJugador getColor() {
        return color;
    }

    public void setSeleccionado(boolean seleccionado) {
        this.seleccionado = seleccionado;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Estilos.colorDe(color));
        g2.fillRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 22, 22);
        if (seleccionado) {
            g2.setColor(Estilos.TEXTO);
            g2.setStroke(new BasicStroke(2f));
        } else {
            g2.setColor(Estilos.BORDE);
            g2.setStroke(new BasicStroke(1f));
        }
        g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 22, 22);
        g2.dispose();
    }
}
