package itson.battleship.network;

import itson.battleship.enums.OrientacionNave;
import itson.battleship.model.Coordenadas;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class NaveColocada {

    private String tipo;
    private OrientacionNave orientacion;
    private Coordenadas posicion;

    public NaveColocada(String tipo, OrientacionNave orientacion, Coordenadas posicion) {
        this.tipo = tipo;
        this.orientacion = orientacion;
        this.posicion = posicion;
    }

    public String getTipo() {
        return tipo;
    }

    public OrientacionNave getOrientacion() {
        return orientacion;
    }

    public Coordenadas getPosicion() {
        return posicion;
    }

    public static String aTexto(List<NaveColocada> naves) {
        StringBuilder texto = new StringBuilder();
        for (NaveColocada nave : naves) {
            if (texto.length() > 0) {
                texto.append("|");
            }
            texto.append(nave.getTipo()).append(",").append(nave.getOrientacion().name()).append(",")
                    .append(nave.getPosicion().getX()).append(",").append(nave.getPosicion().getY());
        }
        return texto.toString();
    }

    public static List<NaveColocada> desdeTexto(String texto) {
        List<NaveColocada> naves = new ArrayList<>();
        if (texto == null || texto.isEmpty()) {
            return naves;
        }
        for (String parte : texto.split("\\|")) {
            String[] valores = parte.split(",");
            Coordenadas posicion = new Coordenadas(Integer.parseInt(valores[2]), Integer.parseInt(valores[3]));
            naves.add(new NaveColocada(valores[0], OrientacionNave.valueOf(valores[1]), posicion));
        }
        return naves;
    }
}
