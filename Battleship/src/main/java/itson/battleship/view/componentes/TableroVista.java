package itson.battleship.view.componentes;

import itson.battleship.enums.MarcaCasilla;
import itson.battleship.model.Coordenadas;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class TableroVista extends JPanel {

    public static final int TAMANO = 10;
    public static final int CELDA = 39;
    public static final int MARGEN_IZQUIERDO = 30;
    public static final int MARGEN_SUPERIOR = 26;

    private static final Color CASILLA = Color.WHITE;
    private static final Color AGUA = new Color(23, 69, 255);
    private static final Color IMPACTO = new Color(240, 0, 0);
    private static final Color AVERIADA = new Color(245, 194, 17);
    private static final Color LINEA = Color.BLACK;
    private static final Color APAGADO = new Color(0, 0, 0, 120);
    private static final String LETRAS = "ABCDEFGHIJ";

    private Color colorNave;
    private Coordenadas casillaError;
    private MarcaCasilla[][] marcas;
    private boolean propio;
    private boolean apagado;
    private IClicCasilla escucha;

    public TableroVista(boolean propio) {
        this.propio = propio;
        this.apagado = false;
        this.colorNave = Estilos.NAVE;
        this.casillaError = null;
        this.marcas = new MarcaCasilla[TAMANO][TAMANO];
        for (int y = 0; y < TAMANO; y++) {
            for (int x = 0; x < TAMANO; x++) {
                marcas[y][x] = MarcaCasilla.VACIA;
            }
        }
        setOpaque(false);
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                hacerClic(e.getX(), e.getY());
            }
        });
    }

    public void setEscucha(IClicCasilla escucha) {
        this.escucha = escucha;
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void setColorNave(Color colorNave) {
        this.colorNave = colorNave;
        repaint();
    }

    public void mostrar(MarcaCasilla[][] marcas, boolean apagado) {
        this.marcas = marcas;
        this.apagado = apagado;
        this.casillaError = null;
        repaint();
    }

    public void marcarError(Coordenadas coord) {
        this.casillaError = coord;
        repaint();
    }

    public Coordenadas casillaEn(int px, int py) {
        if (px < MARGEN_IZQUIERDO || py < MARGEN_SUPERIOR) {
            return null;
        }
        int x = (px - MARGEN_IZQUIERDO) / CELDA;
        int y = (py - MARGEN_SUPERIOR) / CELDA;
        if (x >= TAMANO || y >= TAMANO) {
            return null;
        }
        return new Coordenadas(x, y);
    }

    private void hacerClic(int px, int py) {
        if (escucha == null || apagado) {
            return;
        }
        Coordenadas coord = casillaEn(px, py);
        if (coord != null) {
            escucha.clicEnCasilla(coord);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        g2.setFont(Estilos.fuente(13f));
        g2.setColor(Estilos.TEXTO);
        FontMetrics fm = g2.getFontMetrics();
        for (int i = 0; i < TAMANO; i++) {
            String letra = String.valueOf(LETRAS.charAt(i));
            int xLetra = MARGEN_IZQUIERDO + i * CELDA + (CELDA - fm.stringWidth(letra)) / 2;
            g2.drawString(letra, xLetra, MARGEN_SUPERIOR - 8);
            String numero = String.valueOf(i + 1);
            int yNumero = MARGEN_SUPERIOR + i * CELDA + (CELDA + fm.getAscent()) / 2 - 2;
            g2.drawString(numero, MARGEN_IZQUIERDO - 8 - fm.stringWidth(numero), yNumero);
        }

        for (int y = 0; y < TAMANO; y++) {
            for (int x = 0; x < TAMANO; x++) {
                int px = MARGEN_IZQUIERDO + x * CELDA;
                int py = MARGEN_SUPERIOR + y * CELDA;
                pintarCasilla(g2, marcas[y][x], px, py);
            }
        }

        if (casillaError != null) {
            int px = MARGEN_IZQUIERDO + casillaError.getX() * CELDA;
            int py = MARGEN_SUPERIOR + casillaError.getY() * CELDA;
            g2.setColor(IMPACTO);
            g2.fillRect(px, py, CELDA, CELDA);
            pintarX(g2, px, py);
        }

        g2.setColor(LINEA);
        g2.setStroke(new BasicStroke(1f));
        for (int i = 0; i <= TAMANO; i++) {
            g2.drawLine(MARGEN_IZQUIERDO + i * CELDA, MARGEN_SUPERIOR,
                    MARGEN_IZQUIERDO + i * CELDA, MARGEN_SUPERIOR + TAMANO * CELDA);
            g2.drawLine(MARGEN_IZQUIERDO, MARGEN_SUPERIOR + i * CELDA,
                    MARGEN_IZQUIERDO + TAMANO * CELDA, MARGEN_SUPERIOR + i * CELDA);
        }

        if (apagado) {
            g2.setColor(APAGADO);
            g2.fillRect(MARGEN_IZQUIERDO, MARGEN_SUPERIOR, TAMANO * CELDA + 1, TAMANO * CELDA + 1);
        }
        g2.dispose();
    }

    private void pintarCasilla(Graphics2D g2, MarcaCasilla marca, int px, int py) {
        Color fondo = CASILLA;
        boolean conX = false;
        if (marca == MarcaCasilla.NAVE && propio) {
            fondo = colorNave;
        } else if (marca == MarcaCasilla.AGUA) {
            fondo = AGUA;
        } else if (marca == MarcaCasilla.IMPACTO) {
            conX = true;
            if (propio) {
                fondo = AVERIADA;
            } else {
                fondo = IMPACTO;
            }
        } else if (marca == MarcaCasilla.HUNDIDA) {
            fondo = IMPACTO;
            conX = true;
        }
        g2.setColor(fondo);
        g2.fillRect(px, py, CELDA, CELDA);
        if (conX) {
            pintarX(g2, px, py);
        }
    }

    private void pintarX(Graphics2D g2, int px, int py) {
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2.2f));
        g2.drawLine(px + 10, py + 9, px + CELDA - 10, py + CELDA - 9);
        g2.drawLine(px + CELDA - 10, py + 9, px + 10, py + CELDA - 9);
    }
}
