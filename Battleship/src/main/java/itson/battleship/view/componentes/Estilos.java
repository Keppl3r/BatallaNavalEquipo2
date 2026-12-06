package itson.battleship.view.componentes;

import itson.battleship.enums.ColorJugador;
import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.InputStream;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class Estilos {

    public static final Color FONDO = new Color(11, 11, 11);
    public static final Color PANEL = new Color(0, 0, 0);
    public static final Color TEXTO = new Color(241, 245, 249);
    public static final Color TEXTO_SUAVE = new Color(241, 245, 249, 178);
    public static final Color BOTON_GRIS = new Color(50, 50, 49);
    public static final Color BOTON_ROJO = new Color(122, 21, 21);
    public static final Color BORDE = new Color(51, 65, 85);
    public static final Color BORDE_VENTANA = new Color(71, 85, 105);
    public static final Color CAMPO = new Color(31, 41, 55);
    public static final Color ERROR = new Color(249, 4, 8);
    public static final Color ICONO = new Color(148, 163, 184);
    public static final Color EXITO = new Color(34, 197, 94);
    public static final Color NAVE = new Color(201, 46, 224);

    public static final int ANCHO = 815;
    public static final int ALTO = 558;

    private static Font itim;

    public static Color colorDe(ColorJugador color) {
        if (color == null) {
            return NAVE;
        }
        switch (color) {
            case AZUL:
                return new Color(28, 67, 166);
            case ROJO:
                return new Color(199, 0, 0);
            case VERDE:
                return new Color(52, 134, 8);
            default:
                return new Color(109, 8, 134);
        }
    }

    public static Font fuente(float tamano) {
        if (itim == null) {
            cargarFuente();
        }
        return itim.deriveFont(tamano);
    }

    private static void cargarFuente() {
        try {
            InputStream archivo = Estilos.class.getResourceAsStream("/fonts/Itim-Regular.ttf");
            itim = Font.createFont(Font.TRUETYPE_FONT, archivo);
            GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(itim);
        } catch (Exception e) {
            itim = new Font("SansSerif", Font.PLAIN, 12);
        }
    }
}
