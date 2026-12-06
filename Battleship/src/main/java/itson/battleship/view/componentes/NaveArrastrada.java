package itson.battleship.view.componentes;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JComponent;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class NaveArrastrada extends JComponent {

    private int longitud;
    private boolean vertical;
    private Color colorNave;

    public NaveArrastrada() {
        this.longitud = 1;
        this.vertical = true;
        this.colorNave = Estilos.NAVE;
        setOpaque(false);
        setVisible(false);
    }

    public void mostrar(int longitud, boolean vertical, Color colorNave) {
        this.longitud = longitud;
        this.vertical = vertical;
        this.colorNave = colorNave;
        if (vertical) {
            setSize(TableroVista.CELDA, TableroVista.CELDA * longitud);
        } else {
            setSize(TableroVista.CELDA * longitud, TableroVista.CELDA);
        }
        setVisible(true);
        repaint();
    }

    public void girar(boolean vertical) {
        mostrar(longitud, vertical, colorNave);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        int celda = TableroVista.CELDA;
        for (int i = 0; i < longitud; i++) {
            int x = 0;
            int y = 0;
            if (vertical) {
                y = i * celda;
            } else {
                x = i * celda;
            }
            g2.setColor(new Color(colorNave.getRed(), colorNave.getGreen(), colorNave.getBlue(), 200));
            g2.fillRect(x, y, celda, celda);
            g2.setColor(Color.BLACK);
            g2.drawRect(x, y, celda - 1, celda - 1);
        }
        g2.dispose();
    }
}
