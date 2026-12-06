package itson.battleship.view.componentes;

import java.awt.BasicStroke;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JTextField;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class CampoTexto extends JTextField {

    private boolean conError;
    private String sugerencia;

    public CampoTexto() {
        conError = false;
        sugerencia = "";
        setFont(Estilos.fuente(20f));
        setForeground(Estilos.TEXTO);
        setCaretColor(Estilos.TEXTO);
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(6, 17, 6, 17));
    }

    public void setSugerencia(String sugerencia) {
        this.sugerencia = sugerencia;
        repaint();
    }

    public void setError(boolean conError) {
        this.conError = conError;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Estilos.CAMPO);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
        if (conError) {
            g2.setColor(Estilos.ERROR);
        } else {
            g2.setColor(Estilos.BORDE);
        }
        g2.setStroke(new BasicStroke(1f));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
        if (getText().isEmpty() && !isFocusOwner()) {
            g2.setFont(getFont());
            g2.setColor(Estilos.ICONO);
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(sugerencia, getInsets().left, (getHeight() - fm.getHeight()) / 2 + fm.getAscent());
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
