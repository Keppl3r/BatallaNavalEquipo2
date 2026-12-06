package itson.battleship.peer;

import itson.battleship.dto.ConteoNaves;
import itson.battleship.dto.DatosPartida;
import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.enums.EstadoNave;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.enums.MarcaCasilla;
import itson.battleship.enums.ResultadoColocacion;
import itson.battleship.enums.ResultadoDisparo;
import itson.battleship.model.ConfiguracionPerfil;
import itson.battleship.model.Coordenadas;
import itson.battleship.model.ICopiaPartida;
import itson.battleship.model.IModel;
import itson.battleship.model.Jugador;
import itson.battleship.model.Nave;
import itson.battleship.observer.Observado;
import itson.battleship.observer.Observador;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Kevin Adrian Mendoza Moreno - 215752
 *          David Duarte - 228615
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class PartidaCopia implements ICopiaPartida, IModel, Observado {

    private static final int TAMANO_TABLERO = 10;

    private Jugador jugadorLocal;
    private Jugador rival;
    private DatosPartida datos;
    private long recibidoEn;
    private boolean posicionInvalida;
    private List<Observador> observadores;
    private ConfiguracionPerfil perfilLocal;
    private boolean rivalDesconectado;
    private Jugador ganadorLocal;

    public PartidaCopia(Jugador jugadorLocal) {
        this.jugadorLocal = jugadorLocal;
        this.rival = null;
        this.datos = null;
        this.posicionInvalida = false;
        this.observadores = new ArrayList<>();
        this.perfilLocal = new ConfiguracionPerfil(jugadorLocal);
        this.rivalDesconectado = false;
        this.ganadorLocal = null;
    }

    @Override
    public void actualizarCopia(DatosPartida datos) {
        this.datos = datos;
        this.recibidoEn = System.currentTimeMillis();
        this.posicionInvalida = false;
        String nombreRival = datos.getJugador1();
        if (nombreRival.equals(jugadorLocal.getNombre())) {
            nombreRival = datos.getJugador2();
        }
        if (rival == null || !rival.getNombre().equals(nombreRival)) {
            rival = new Jugador(nombreRival, null, null);
        }
        actualizarEstado(jugadorLocal);
        actualizarEstado(rival);
        notificarObservadores();
    }

    private void actualizarEstado(Jugador jugador) {
        if (jugador.getNombre().equals(datos.getAbandono())) {
            jugador.setEstado(EstadoJugador.ABANDONADO);
        } else if (datos.getListos().contains(jugador.getNombre())) {
            jugador.setEstado(EstadoJugador.LISTO);
        } else if (datos.getEstadoPartida() == EstadoPartida.EN_CURSO) {
            jugador.setEstado(EstadoJugador.JUGANDO);
        }
    }

    @Override
    public boolean validarDisparo(Coordenadas coord) {
        if (datos == null || datos.getEstadoPartida() != EstadoPartida.EN_CURSO) {
            return false;
        }
        if (obtenerJugadorEnTurno() != jugadorLocal) {
            return false;
        }
        if (!esCoordenadaDentroDelTablero(coord)) {
            return false;
        }
        MarcaCasilla marca = obtenerTablero(rival)[coord.getY()][coord.getX()];
        if (marca != MarcaCasilla.VACIA) {
            posicionInvalida = true;
            notificarObservadores();
            return false;
        }
        return true;
    }

    @Override
    public ResultadoColocacion colocarNave(Jugador jugador, Nave nave, Coordenadas coord) {
        ResultadoColocacion resultado = jugadorLocal.getTablero().colocarNave(nave, coord);
        if (resultado == ResultadoColocacion.COLOCADA) {
            notificarObservadores();
        }
        return resultado;
    }

    @Override
    public void limpiarTablero(Jugador jugador) {
        jugadorLocal.getTablero().limpiar();
        notificarObservadores();
    }

    @Override
    public boolean confirmarTablero(Jugador jugador) {
        boolean confirmado = jugadorLocal.confirmarTablero();
        if (confirmado) {
            notificarObservadores();
        }
        return confirmado;
    }

    @Override
    public List<Nave> obtenerFlota() {
        return jugadorLocal.getTablero().getNaves();
    }

    @Override
    public void agregarObservador(Observador observador) {
        observadores.add(observador);
    }

    @Override
    public void quitarObservador(Observador observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores() {
        for (Observador observador : observadores) {
            observador.actualizar();
        }
    }

    private Jugador buscarJugador(String nombre) {
        if (nombre == null || nombre.isEmpty() || datos == null) {
            return null;
        }
        if (nombre.equals(jugadorLocal.getNombre())) {
            return jugadorLocal;
        }
        return rival;
    }

    private boolean esJugador1(Jugador jugador) {
        return datos.getJugador1().equals(jugador.getNombre());
    }

    @Override
    public EstadoPartida obtenerEstadoPartida() {
        if (rivalDesconectado) {
            return EstadoPartida.FINALIZADA;
        }
        if (datos == null) {
            return EstadoPartida.ESPERANDO_JUGADOR;
        }
        return datos.getEstadoPartida();
    }

    @Override
    public Jugador obtenerGanador() {
        if (rivalDesconectado) {
            return ganadorLocal;
        }
        if (datos == null) {
            return null;
        }
        return buscarJugador(datos.getGanador());
    }

    @Override
    public Jugador obtenerJugadorEnTurno() {
        if (datos == null) {
            return null;
        }
        return buscarJugador(datos.getJugadorEnTurno());
    }

    @Override
    public int obtenerTiempoRestante() {
        if (datos == null) {
            return 0;
        }
        long transcurrido = (System.currentTimeMillis() - recibidoEn) / 1000;
        int restante = datos.getTiempoRestante() - (int) transcurrido;
        if (restante < 0) {
            return 0;
        }
        return restante;
    }

    @Override
    public ResultadoDisparo obtenerResultadoDisparo() {
        if (datos == null) {
            return null;
        }
        return datos.getResultado();
    }

    @Override
    public Coordenadas obtenerCoordenadaDisparo() {
        if (datos == null || !datos.hayCoordenada()) {
            return null;
        }
        return new Coordenadas(datos.getCoordenadaX(), datos.getCoordenadaY());
    }

    @Override
    public EstadoNave obtenerEstadoNaveImpactada() {
        if (datos == null) {
            return null;
        }
        return datos.getEstadoNave();
    }

    @Override
    public String obtenerTipoNaveImpactada() {
        if (datos == null) {
            return null;
        }
        return datos.getTipoNave();
    }

    @Override
    public boolean hayPosicionInvalida() {
        if (posicionInvalida) {
            return true;
        }
        return datos != null && datos.isPosicionInvalida();
    }

    @Override
    public boolean hayTiempoAgotado() {
        return datos != null && datos.isTiempoAgotado();
    }

    @Override
    public boolean esCoordenadaDentroDelTablero(Coordenadas coord) {
        return coord.getX() >= 0 && coord.getX() < TAMANO_TABLERO
                && coord.getY() >= 0 && coord.getY() < TAMANO_TABLERO;
    }

    @Override
    public String obtenerCodigo() {
        if (datos == null) {
            return "";
        }
        return datos.getCodigo();
    }

    @Override
    public List<Jugador> obtenerJugadores() {
        List<Jugador> jugadores = new ArrayList<>();
        if (datos == null) {
            return jugadores;
        }
        jugadores.add(rival);
        if (!datos.getJugador2().isEmpty()) {
            jugadores.add(jugadorLocal);
        }
        return jugadores;
    }

    @Override
    public Jugador obtenerTirador() {
        if (posicionInvalida) {
            return jugadorLocal;
        }
        if (datos == null) {
            return null;
        }
        return buscarJugador(datos.getTirador());
    }

    @Override
    public MarcaCasilla[][] obtenerTablero(Jugador jugador) {
        MarcaCasilla[][] marcas = new MarcaCasilla[TAMANO_TABLERO][TAMANO_TABLERO];
        MarcaCasilla[][] recibido = null;
        if (datos != null) {
            if (esJugador1(jugador)) {
                recibido = datos.getTablero1();
            } else {
                recibido = datos.getTablero2();
            }
        }
        for (int y = 0; y < TAMANO_TABLERO; y++) {
            for (int x = 0; x < TAMANO_TABLERO; x++) {
                MarcaCasilla marca = MarcaCasilla.VACIA;
                if (recibido != null) {
                    marca = recibido[y][x];
                }
                if (marca == MarcaCasilla.VACIA && jugador == jugadorLocal && jugadorLocal.getTablero() != null
                        && jugadorLocal.getTablero().buscarNaveEnCasilla(new Coordenadas(x, y)) != null) {
                    marca = MarcaCasilla.NAVE;
                }
                marcas[y][x] = marca;
            }
        }
        return marcas;
    }

    @Override
    public List<ConteoNaves> obtenerMarcador(Jugador jugador) {
        if (datos == null) {
            return new ArrayList<>();
        }
        if (esJugador1(jugador)) {
            return datos.getMarcador1();
        }
        return datos.getMarcador2();
    }

    @Override
    public int obtenerNavesPendientes(Jugador jugador, String tipo) {
        if (jugador.getTablero() == null) {
            return 0;
        }
        return jugador.getTablero().contarNavesPendientes(tipo);
    }

    @Override
    public boolean estaFlotaCompleta(Jugador jugador) {
        if (jugador.getTablero() == null) {
            return false;
        }
        return jugador.getTablero().estaFlotaCompleta();
    }

    @Override
    public boolean[][] obtenerCasillasOcupadas(Jugador jugador) {
        if (jugador.getTablero() == null) {
            return new boolean[TAMANO_TABLERO][TAMANO_TABLERO];
        }
        return jugador.getTablero().obtenerCasillasOcupadas();
    }

    @Override
    public boolean tableroConfirmado(Jugador jugador) {
        if (jugador == jugadorLocal) {
            return jugadorLocal.getTablero() != null && jugadorLocal.getTablero().estaConfirmado();
        }
        if (datos == null) {
            return false;
        }
        return datos.getConfirmados().contains(jugador.getNombre());
    }

    @Override
    public boolean tablerosConfirmados() {
        if (rival == null) {
            return false;
        }
        return tableroConfirmado(jugadorLocal) && tableroConfirmado(rival);
    }

    @Override
    public void cambiarNombre(Jugador jugador, String nombre) {
        perfilLocal.cambiarNombre(nombre);
        notificarObservadores();
    }

    @Override
    public void seleccionarColor(Jugador jugador, ColorJugador color) {
        perfilLocal.seleccionarColor(color);
        notificarObservadores();
    }

    @Override
    public boolean confirmarPerfil(Jugador jugador) {
        boolean confirmado = perfilLocal.confirmarPerfil();
        if (confirmado) {
            notificarObservadores();
        }
        return confirmado;
    }

    @Override
    public boolean haElegidoNombre(Jugador jugador) {
        return jugador == jugadorLocal && perfilLocal.haElegidoNombre();
    }

    @Override
    public boolean haElegidoColor(Jugador jugador) {
        return jugador == jugadorLocal && perfilLocal.haElegidoColor();
    }

    @Override
    public boolean hayNombreInvalido(Jugador jugador) {
        return jugador == jugadorLocal && perfilLocal.hayNombreInvalido();
    }

    @Override
    public boolean hayColorInvalido(Jugador jugador) {
        return jugador == jugadorLocal && perfilLocal.hayColorInvalido();
    }

    @Override
    public boolean perfilConfirmado(Jugador jugador) {
        return jugador == jugadorLocal && perfilLocal.estaConfirmado();
    }

    @Override
    public boolean hayAbandono() {
        if (rivalDesconectado) {
            return true;
        }
        return datos != null && !datos.getAbandono().isEmpty();
    }

    @Override
    public void registrarAbandonoRival() {
        if (rival == null || obtenerEstadoPartida() == EstadoPartida.FINALIZADA) {
            return;
        }
        if (obtenerEstadoPartida() == EstadoPartida.EN_CURSO) {
            ganadorLocal = jugadorLocal;
        }
        rival.setEstado(EstadoJugador.ABANDONADO);
        rivalDesconectado = true;
        notificarObservadores();
    }

    @Override
    public boolean hayCodigoInvalido() {
        return datos != null && datos.isCodigoInvalido();
    }

    @Override
    public boolean hayPartidaLlena() {
        return datos != null && datos.isPartidaLlena();
    }
}
