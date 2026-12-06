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
public class FilaJugador extends JPanel {

    private static final Color FONDO_FILA = new Color(5, 5, 5);
    private static final Color FONDO_LISTO = new Color(11, 11, 11);
    private static final Color BORDE_LISTO = new Color(32, 147, 35);
    private static final Color TEXTO_LISTO = new Color(30, 139, 33);
    private static final Color TEXTO_PENDIENTE = new Color(241, 245, 249, 115);

    private String nombre;
    private boolean listo;
    private boolean vacia;

    public FilaJugador() {
        this.nombre = "";
        this.listo = false;
        this.vacia = true;
        setOpaque(false);
    }

    public void mostrarJugador(String nombre, boolean listo) {
        this.nombre = nombre;
        this.listo = listo;
        this.vacia = false;
        repaint();
    }

    public void mostrarVacia() {
        this.vacia = true;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        g2.setColor(FONDO_FILA);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);

        g2.setFont(Estilos.fuente(20f));
        FontMetrics fm = g2.getFontMetrics();
        int yTexto = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();

        if (vacia) {
            g2.setColor(TEXTO_PENDIENTE);
            g2.drawString("Esperando rival...", 126, yTexto);
            g2.dispose();
            return;
        }

        g2.setColor(Estilos.TEXTO);
        g2.drawString(recortar(nombre, fm, 360), 126, yTexto);

        int xPastilla = 506;
        int yPastilla = 15;
        int anchoPastilla = 127;
        int altoPastilla = 59;
        String estado;
        if (listo) {
            g2.setColor(FONDO_LISTO);
            g2.fillRoundRect(xPastilla, yPastilla, anchoPastilla, altoPastilla, 40, 40);
            g2.setColor(BORDE_LISTO);
            g2.setStroke(new BasicStroke(1.2f));
            g2.drawRoundRect(xPastilla, yPastilla, anchoPastilla, altoPastilla, 40, 40);
            g2.setColor(TEXTO_LISTO);
            estado = "LISTO";
        } else {
            g2.setColor(TEXTO_PENDIENTE);
            estado = "Sin confirmar";
        }
        int xEstado = xPastilla + (anchoPastilla - fm.stringWidth(estado)) / 2;
        g2.drawString(estado, xEstado, yTexto);
        g2.dispose();
    }

    private String recortar(String texto, FontMetrics fm, int anchoMaximo) {
        if (fm.stringWidth(texto) <= anchoMaximo) {
            return texto;
        }
        String recortado = texto;
        while (recortado.length() > 0 && fm.stringWidth(recortado + "...") > anchoMaximo) {
            recortado = recortado.substring(0, recortado.length() - 1);
        }
        return recortado + "...";
    }
}
