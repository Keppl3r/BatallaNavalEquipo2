package itson.battleship.view.componentes;

import itson.battleship.dto.ConteoNaves;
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
        String titulo = "MARCADOR";
        g2.drawString(titulo, (getWidth() - fm.stringWidth(titulo)) / 2, 30);

        g2.setFont(Estilos.fuente(17f));
        fm = g2.getFontMetrics();
        g2.setColor(GRIS);
        dibujarCentrado(g2, fm, "Tu", 172, 76);
        dibujarCentrado(g2, fm, "Enemigo", 248, 76);

        int y = 110;
        for (int i = 0; i < propio.size(); i++) {
            g2.setColor(GRIS);
            g2.drawString(nombreTipo(propio.get(i).getTipo()), 16, y);
            dibujarConteo(g2, fm, propio.get(i), 172, y);
            g2.setColor(GRIS);
            dibujarCentrado(g2, fm, "|", 210, y);
            if (i < enemigo.size()) {
                dibujarConteo(g2, fm, enemigo.get(i), 248, y);
            }
            y += 24;
        }
        dibujarLeyenda(g2);
        g2.dispose();
    }

    private void dibujarConteo(Graphics2D g2, FontMetrics fm, ConteoNaves conteo, int centro, int y) {
        String sinDanos = String.valueOf(conteo.getSinDanos());
        String averiadas = String.valueOf(conteo.getAveriadas());
        String hundidas = String.valueOf(conteo.getHundidas());
        String separador = " \u00B7 ";
        int ancho = fm.stringWidth(sinDanos + separador + averiadas + separador + hundidas);
        int x = centro - ancho / 2;
        x = dibujarParte(g2, fm, sinDanos, VERDE, x, y);
        x = dibujarParte(g2, fm, separador, GRIS, x, y);
        x = dibujarParte(g2, fm, averiadas, AMARILLO, x, y);
        x = dibujarParte(g2, fm, separador, GRIS, x, y);
        dibujarParte(g2, fm, hundidas, ROJO, x, y);
    }

    private int dibujarParte(Graphics2D g2, FontMetrics fm, String texto, Color color, int x, int y) {
        g2.setColor(color);
        g2.drawString(texto, x, y);
        return x + fm.stringWidth(texto);
    }

    private void dibujarLeyenda(Graphics2D g2) {
        g2.setFont(Estilos.fuente(13f));
        FontMetrics fm = g2.getFontMetrics();
        String[] textos = {"Intactas", "Averiadas", "Hundidas"};
        Color[] colores = {VERDE, AMARILLO, ROJO};
        int espacio = 14;
        int ancho = 0;
        for (int i = 0; i < textos.length; i++) {
            ancho += 12 + fm.stringWidth(textos[i]);
        }
        ancho += espacio * (textos.length - 1);
        int x = (getWidth() - ancho) / 2;
        int y = getHeight() - 14;
        for (int i = 0; i < textos.length; i++) {
            g2.setColor(colores[i]);
            g2.fillOval(x, y - 8, 8, 8);
            x += 12;
            g2.setColor(GRIS);
            g2.drawString(textos[i], x, y);
            x += fm.stringWidth(textos[i]) + espacio;
        }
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