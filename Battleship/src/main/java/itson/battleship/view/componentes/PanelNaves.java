package itson.battleship.view.componentes;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class PanelNaves extends PanelRedondeado {

    public static final String[] TIPOS = {"PortaAviones", "Crucero", "Submarino", "Barco"};
    public static final int[] LONGITUDES = {4, 3, 2, 1};

    private static final int[] COLUMNAS = {39, 103, 167, 239};
    private static final int CELDA = 40;
    private static final int BASE = 233;

    private int[] pendientes;
    private Color colorNave;

    public PanelNaves() {
        this.pendientes = new int[]{2, 2, 4, 3};
        this.colorNave = Estilos.NAVE;
    }

    public void mostrar(int[] pendientes, Color colorNave) {
        this.pendientes = pendientes;
        this.colorNave = colorNave;
        repaint();
    }

    public String tipoEn(int px, int py) {
        for (int i = 0; i < TIPOS.length; i++) {
            int arriba = BASE - LONGITUDES[i] * CELDA;
            if (px >= COLUMNAS[i] && px < COLUMNAS[i] + CELDA && py >= arriba && py < BASE) {
                return TIPOS[i];
            }
        }
        return null;
    }

    public static int longitudDe(String tipo) {
        for (int i = 0; i < TIPOS.length; i++) {
            if (TIPOS[i].equals(tipo)) {
                return LONGITUDES[i];
            }
        }
        return 1;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        g2.setFont(Estilos.fuente(20f));
        g2.setColor(Estilos.TEXTO);
        g2.drawString("NAVES DISPONIBLES:", 39, 46);

        g2.setFont(Estilos.fuente(22f));
        FontMetrics fm = g2.getFontMetrics();
        for (int i = 0; i < TIPOS.length; i++) {
            for (int j = 0; j < LONGITUDES[i]; j++) {
                int y = BASE - (j + 1) * CELDA;
                g2.setColor(colorNave);
                g2.fillRect(COLUMNAS[i], y, CELDA, CELDA);
                g2.setColor(Estilos.PANEL);
                g2.drawRect(COLUMNAS[i], y, CELDA, CELDA);
            }
            String cantidad = "x" + pendientes[i];
            g2.setColor(Estilos.TEXTO);
            g2.drawString(cantidad, COLUMNAS[i] + (CELDA - fm.stringWidth(cantidad)) / 2, BASE + 36);
        }
        g2.dispose();
    }
}
