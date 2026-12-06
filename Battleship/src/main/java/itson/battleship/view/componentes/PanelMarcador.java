package itson.battleship.view.componentes;

import itson.battleship.model.ConteoNaves;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JPanel;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class PanelMarcador extends JPanel {

    private static final Color VERDE = new Color(57, 255, 20);
    private static final Color AMARILLO = new Color(245, 194, 17);
    private static final Color ROJO = new Color(240, 0, 0);
    private static final Color GRIS = new Color(150, 150, 150);

    private List<ConteoNaves> propio;
    private List<ConteoNaves> enemigo;

    public PanelMarcador() {
        this.propio = new ArrayList<>();
        this.enemigo = new ArrayList<>();
        setOpaque(false);
    }

    public void mostrar(List<ConteoNaves> propio, List<ConteoNaves> enemigo) {
        this.propio = propio;
        this.enemigo = enemigo;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setColor(Estilos.PANEL);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);

        g2.setFont(Estilos.fuente(18f));
        g2.setColor(Estilos.TEXTO);
        FontMetrics fm = g2.getFontMetrics();
        String titulo = "NAVES DISPONIBLES:";
        g2.drawString(titulo, (getWidth() - fm.stringWidth(titulo)) / 2, 30);

        g2.setFont(Estilos.fuente(17f));
        fm = g2.getFontMetrics();
        g2.setColor(GRIS);
        dibujarCentrado(g2, fm, "Tu", 160, 76);
        dibujarCentrado(g2, fm, "Enemigo", 241, 76);

        int y = 110;
        for (int i = 0; i < propio.size(); i++) {
            g2.setColor(GRIS);
            g2.drawString(nombreTipo(propio.get(i).getTipo()), 16, y);
            dibujarConteo(g2, fm, propio.get(i), 160, y);
            g2.setColor(GRIS);
            dibujarCentrado(g2, fm, "|", 200, y);
            if (i < enemigo.size()) {
                dibujarConteo(g2, fm, enemigo.get(i), 241, y);
            }
            y += 24;
        }
        g2.dispose();
    }

    private void dibujarConteo(Graphics2D g2, FontMetrics fm, ConteoNaves conteo, int centro, int y) {
        if (conteo.getHundidas() > 0) {
            g2.setColor(ROJO);
        } else if (conteo.getAveriadas() > 0) {
            g2.setColor(AMARILLO);
        } else {
            g2.setColor(VERDE);
        }
        dibujarCentrado(g2, fm, conteo.getSinDanos() + "/" + conteo.getTotal(), centro, y);
    }

    private void dibujarCentrado(Graphics2D g2, FontMetrics fm, String texto, int centro, int y) {
        g2.drawString(texto, centro - fm.stringWidth(texto) / 2, y);
    }

    public static String nombreTipo(String tipo) {
        if ("PortaAviones".equals(tipo)) {
            return "Porta aviones";
        }
        if ("Crucero".equals(tipo)) {
            return "Cruceros";
        }
        if ("Submarino".equals(tipo)) {
            return "Submarinos";
        }
        return "Barcos";
    }
}
