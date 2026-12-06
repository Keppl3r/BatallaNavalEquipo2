package itson.battleship.model;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 */
public class ConteoNaves {

    private String tipo;
    private int total;
    private int sinDanos;
    private int averiadas;
    private int hundidas;

    public ConteoNaves(String tipo, int total, int sinDanos, int averiadas, int hundidas) {
        this.tipo = tipo;
        this.total = total;
        this.sinDanos = sinDanos;
        this.averiadas = averiadas;
        this.hundidas = hundidas;
    }

    public String getTipo() {
        return tipo;
    }

    public int getTotal() {
        return total;
    }

    public int getSinDanos() {
        return sinDanos;
    }

    public int getAveriadas() {
        return averiadas;
    }

    public int getHundidas() {
        return hundidas;
    }
}
