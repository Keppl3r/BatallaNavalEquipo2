package itson.battleship.view.componentes;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

/**
 *
 * @author Jonatan Josue Castelo Peraza - 107624
 */
public class PanelRedondeado extends JPanel {

    public PanelRedondeado() {
        setLayout(null);
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(new Color(0, 0, 0, 60));
        g2.fillRoundRect(2, 5, getWidth() - 4, getHeight() - 5, 30, 30);
        g2.setColor(Estilos.PANEL);
        g2.fillRoundRect(0, 0, getWidth() - 2, getHeight() - 5, 30, 30);
        g2.dispose();
    }
}
