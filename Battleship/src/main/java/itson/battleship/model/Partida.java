package itson.battleship.model;

import itson.battleship.enums.ColorJugador;
import itson.battleship.enums.ResultadoDisparo;
import itson.battleship.enums.EstadoPartida;
import itson.battleship.enums.EstadoJugador;
import itson.battleship.enums.EstadoNave;
import itson.battleship.enums.MarcaCasilla;
import itson.battleship.enums.ResultadoColocacion;
import itson.battleship.network.DatosPartida;
import itson.battleship.observer.Observado;
import itson.battleship.observer.Observador;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *
 * @author Jesús Rodrigo Villegas Argüelles - 261186
 *          Kevin Adrian Mendoza Moreno - 215752
 *          David Duarte - 228615
 *          Luis Francisco Salido Varela - 187523
 *          Jonatan Josue Castelo Peraza - 107624
 */
public class Partida implements IPartida, IModel, Observado {

    private static final int TAMANO_TABLERO = 10;
    private static final String[] TIPOS_NAVE = {"PortaAviones", "Crucero", "Submarino", "Barco"};

    private EstadoPartida estado;
    private String nombre;
    private String codigo;
    private boolean posicionInvalida;
    private boolean tiempoAgotado;
    private Disparo ultimoDisparo;
    private List<Observador> observadores;
    private Turno turno;
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador ganador;
    private Jugador tirador;
    private Coordenadas coordenadaDisparo;
    private Jugador desertor;
    private ConfiguracionPerfil perfil1;
    private ConfiguracionPerfil perfil2;
    private int tiempoLimite;
    private boolean codigoInvalido;
    private boolean partidaLlena;

    public Partida(String nombre, Jugador jugador1, Jugador jugador2, int tiempoLimite) {
        this.nombre = nombre;
        this.codigo = "";
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.estado = EstadoPartida.ESPERANDO_TABLEROS;
        this.observadores = new ArrayList<>();
        this.turno = new Turno(jugador1, jugador2, tiempoLimite);
        this.posicionInvalida = false;
        this.tiempoAgotado = false;
        this.ultimoDisparo = null;
        this.ganador = null;
        this.tirador = null;
        this.coordenadaDisparo = null;
        this.desertor = null;
        this.perfil1 = new ConfiguracionPerfil(jugador1);
        this.perfil2 = new ConfiguracionPerfil(jugador2);
        this.tiempoLimite = tiempoLimite;
        this.codigoInvalido = false;
        this.partidaLlena = false;
    }

    public Partida(String nombre, int tiempoLimite) {
        this.nombre = nombre;
        this.codigo = "";
        this.jugador1 = null;
        this.jugador2 = null;
        this.estado = EstadoPartida.ESPERANDO_JUGADOR;
        this.observadores = new ArrayList<>();
        this.turno = null;
        this.posicionInvalida = false;
        this.tiempoAgotado = false;
        this.ultimoDisparo = null;
        this.ganador = null;
        this.tirador = null;
        this.coordenadaDisparo = null;
        this.desertor = null;
        this.perfil1 = null;
        this.perfil2 = null;
        this.tiempoLimite = tiempoLimite;
        this.codigoInvalido = false;
        this.partidaLlena = false;
    }

    public Partida(String nombre, String codigo, Jugador host, Jugador rival, int tiempoLimite) {
        this(nombre, tiempoLimite);
        this.codigo = codigo;
        this.jugador1 = host;
        this.jugador2 = rival;
        this.turno = new Turno(host, rival, tiempoLimite);
        this.perfil1 = new ConfiguracionPerfil(host);
        this.perfil2 = new ConfiguracionPerfil(rival);
    }

    @Override
    public void crearPartida(Jugador host) {
        codigo = generarCodigo();
        jugador1 = host;
        perfil1 = new ConfiguracionPerfil(host);
        estado = EstadoPartida.ESPERANDO_JUGADOR;
        notificarObservadores();
    }

    @Override
    public void unirsePartida(Jugador rival, String codigo) {
        codigoInvalido = false;
        partidaLlena = false;
        if (jugador1 == null || codigo == null || !this.codigo.equalsIgnoreCase(codigo.trim())) {
            codigoInvalido = true;
            notificarObservadores();
            return;
        }
        if (jugador2 != null) {
            partidaLlena = true;
            notificarObservadores();
            return;
        }
        jugador2 = rival;
        perfil2 = new ConfiguracionPerfil(rival);
        turno = new Turno(jugador1, jugador2, tiempoLimite);
        notificarObservadores();
    }

    private String generarCodigo() {
        String letras = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        Random random = new Random();
        String nuevoCodigo = "";
        for (int i = 0; i < 5; i++) {
            nuevoCodigo += letras.charAt(random.nextInt(letras.length()));
        }
        return nuevoCodigo;
    }

    @Override
    public void marcarListo(Jugador jugador) {
        jugador.marcarListo();
        notificarObservadores();
    }

    @Override
    public void iniciarPartida() {
        cambiarEstado(EstadoPartida.ESPERANDO_TABLEROS);
        notificarObservadores();
    }

    @Override
    public boolean jugadoresListos() {
        if (jugador1 == null || jugador2 == null) {
            return false;
        }
        boolean hostListo = jugador1.estaListo();
        boolean rivalListo = jugador2.estaListo();
        return hostListo && rivalListo;
    }

    private void cambiarEstado(EstadoPartida estado) {
        this.estado = estado;
    }

    @Override
    public void iniciar() {
        turno.seleccionarPrimerTurno();
        turno.iniciarTiempo();
        jugador1.setEstado(EstadoJugador.JUGANDO);
        jugador2.setEstado(EstadoJugador.JUGANDO);
        estado = EstadoPartida.EN_CURSO;
        notificarObservadores();
    }

    @Override
    public ResultadoColocacion colocarNave(Jugador jugador, Nave nave, Coordenadas coord) {
        ResultadoColocacion resultado = jugador.getTablero().colocarNave(nave, coord);
        if (resultado == ResultadoColocacion.COLOCADA) {
            notificarObservadores();
        }
        return resultado;
    }

    @Override
    public void limpiarTablero(Jugador jugador) {
        jugador.getTablero().limpiar();
        notificarObservadores();
    }

    @Override
    public boolean confirmarTablero(Jugador jugador) {
        boolean confirmado = jugador.confirmarTablero();
        if (confirmado) {
            notificarObservadores();
        }
        return confirmado;
    }

    @Override
    public DatosPartida realizarDisparo(Coordenadas coord) {
        limpiarUltimaAccion();
        if (estado != EstadoPartida.EN_CURSO) {
            return obtenerDatos();
        }
        Jugador atacante = turno.obtenerJugadorEnTurno();
        Jugador oponente = obtenerOponente(atacante);
        Tablero tableroOponente = oponente.getTablero();
        tirador = atacante;
        coordenadaDisparo = coord;
        if (!turno.validarTiempoTurno()) {
            tiempoAgotado = true;
            turno.cambiarTurno();
            notificarObservadores();
            return obtenerDatos();
        }
        Disparo disparo = new Disparo(coord, tableroOponente);
        if (!disparo.validarPosicion()) {
            marcarPosicionInvalida();
            notificarObservadores();
            return obtenerDatos();
        }
        disparo.evaluarDisparo();
        tableroOponente.marcarCasilla(coord);
        ultimoDisparo = disparo;
        if (disparo.getResultado() == ResultadoDisparo.IMPACTO) {
            if (verificarFinPartida()) {
                finalizarPartida(atacante);
            } else {
                turno.darTurnoExtra();
            }
        } else {
            turno.cambiarTurno();
        }
        notificarObservadores();
        return obtenerDatos();
    }

    @Override
    public DatosPartida revisarTiempo() {
        if (estado != EstadoPartida.EN_CURSO || turno.validarTiempoTurno()) {
            return null;
        }
        limpiarUltimaAccion();
        tirador = turno.obtenerJugadorEnTurno();
        tiempoAgotado = true;
        turno.cambiarTurno();
        notificarObservadores();
        return obtenerDatos();
    }

    @Override
    public DatosPartida obtenerDatos() {
        String nombreEnTurno = nombreDe(obtenerJugadorEnTurno());
        List<String> listos = new ArrayList<>();
        if (jugador1 != null && jugador1.estaListo()) {
            listos.add(jugador1.getNombre());
        }
        if (jugador2 != null && jugador2.estaListo()) {
            listos.add(jugador2.getNombre());
        }
        List<String> confirmados = new ArrayList<>();
        if (tableroConfirmado(jugador1)) {
            confirmados.add(jugador1.getNombre());
        }
        if (tableroConfirmado(jugador2)) {
            confirmados.add(jugador2.getNombre());
        }
        String nombreGanador = "";
        if (ganador != null) {
            nombreGanador = ganador.getNombre();
        }
        String nombreAbandono = "";
        if (desertor != null) {
            nombreAbandono = desertor.getNombre();
        }
        String nombreTirador = "";
        if (tirador != null) {
            nombreTirador = tirador.getNombre();
        }
        return new DatosPartida(estado, codigo, nombreDe(jugador1), nombreDe(jugador2), listos,
                confirmados, nombreEnTurno, nombreGanador, nombreAbandono, obtenerTiempoRestante(),
                obtenerResultadoDisparo(), obtenerEstadoNaveImpactada(), obtenerTipoNaveImpactada(),
                coordenadaDisparo, nombreTirador, posicionInvalida, tiempoAgotado,
                ocultarNaves(obtenerTablero(jugador1)), ocultarNaves(obtenerTablero(jugador2)),
                obtenerMarcador(jugador1), obtenerMarcador(jugador2), codigoInvalido, partidaLlena);
    }

    private String nombreDe(Jugador jugador) {
        if (jugador == null) {
            return "";
        }
        return jugador.getNombre();
    }

    public boolean verificarFinPartida() {
        Jugador oponente = obtenerOponente(turno.obtenerJugadorEnTurno());
        return oponente.getTablero().contarNavesSinHundir() == 0;
    }

    public void finalizarPartida(Jugador ganador) {
        this.ganador = ganador;
        this.estado = EstadoPartida.FINALIZADA;
    }

    private void marcarPosicionInvalida() {
        posicionInvalida = true;
    }

    private void limpiarUltimaAccion() {
        posicionInvalida = false;
        tiempoAgotado = false;
        ultimoDisparo = null;
        tirador = null;
        coordenadaDisparo = null;
    }

    private Jugador obtenerOponente(Jugador jugador) {
        if (jugador == jugador1) {
            return jugador2;
        }
        return jugador1;
    }

    private MarcaCasilla[][] ocultarNaves(MarcaCasilla[][] marcas) {
        MarcaCasilla[][] sinNaves = new MarcaCasilla[TAMANO_TABLERO][TAMANO_TABLERO];
        for (int y = 0; y < TAMANO_TABLERO; y++) {
            for (int x = 0; x < TAMANO_TABLERO; x++) {
                if (marcas[y][x] == MarcaCasilla.NAVE) {
                    sinNaves[y][x] = MarcaCasilla.VACIA;
                } else {
                    sinNaves[y][x] = marcas[y][x];
                }
            }
        }
        return sinNaves;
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

    @Override
    public EstadoPartida obtenerEstadoPartida() {
        return estado;
    }

    @Override
    public Jugador obtenerGanador() {
        return ganador;
    }

    @Override
    public Jugador obtenerJugadorEnTurno() {
        if (turno == null) {
            return null;
        }
        return turno.obtenerJugadorEnTurno();
    }

    @Override
    public int obtenerTiempoRestante() {
        if (turno == null) {
            return 0;
        }
        return turno.obtenerTiempoRestante();
    }

    @Override
    public ResultadoDisparo obtenerResultadoDisparo() {
        if (ultimoDisparo == null) {
            return null;
        }
        return ultimoDisparo.getResultado();
    }

    @Override
    public Coordenadas obtenerCoordenadaDisparo() {
        return coordenadaDisparo;
    }

    @Override
    public EstadoNave obtenerEstadoNaveImpactada() {
        if (ultimoDisparo == null) {
            return null;
        }
        return ultimoDisparo.getEstadoNaveImpactada();
    }

    @Override
    public String obtenerTipoNaveImpactada() {
        if (ultimoDisparo == null || ultimoDisparo.getNaveImpactada() == null) {
            return null;
        }
        return ultimoDisparo.getNaveImpactada().getTipo();
    }

    @Override
    public boolean hayPosicionInvalida() {
        return posicionInvalida;
    }

    @Override
    public boolean hayTiempoAgotado() {
        return tiempoAgotado;
    }

    @Override
    public boolean esCoordenadaDentroDelTablero(Coordenadas coord) {
        Jugador oponente = obtenerOponente(turno.obtenerJugadorEnTurno());
        return oponente.getTablero().validarCoordenada(coord);
    }

    @Override
    public String obtenerCodigo() {
        return codigo;
    }

    @Override
    public List<Jugador> obtenerJugadores() {
        List<Jugador> jugadores = new ArrayList<>();
        if (jugador1 != null) {
            jugadores.add(jugador1);
        }
        if (jugador2 != null) {
            jugadores.add(jugador2);
        }
        return jugadores;
    }

    @Override
    public Jugador obtenerTirador() {
        return tirador;
    }

    @Override
    public MarcaCasilla[][] obtenerTablero(Jugador jugador) {
        Tablero tablero = null;
        if (jugador != null) {
            tablero = jugador.getTablero();
        }
        MarcaCasilla[][] marcas = new MarcaCasilla[TAMANO_TABLERO][TAMANO_TABLERO];
        for (int y = 0; y < TAMANO_TABLERO; y++) {
            for (int x = 0; x < TAMANO_TABLERO; x++) {
                if (tablero == null) {
                    marcas[y][x] = MarcaCasilla.VACIA;
                } else {
                    marcas[y][x] = calcularMarca(tablero.getCasilla(new Coordenadas(x, y)));
                }
            }
        }
        return marcas;
    }

    private MarcaCasilla calcularMarca(Casilla casilla) {
        if (!casilla.estaDisparada()) {
            if (casilla.tieneNave()) {
                return MarcaCasilla.NAVE;
            }
            return MarcaCasilla.VACIA;
        }
        if (!casilla.tieneNave()) {
            return MarcaCasilla.AGUA;
        }
        if (casilla.getNave().estaHundida()) {
            return MarcaCasilla.HUNDIDA;
        }
        return MarcaCasilla.IMPACTO;
    }

    @Override
    public List<ConteoNaves> obtenerMarcador(Jugador jugador) {
        List<ConteoNaves> marcador = new ArrayList<>();
        if (jugador == null || jugador.getTablero() == null) {
            return marcador;
        }
        List<Nave> naves = buscarNaves(jugador.getTablero());
        for (String tipo : TIPOS_NAVE) {
            int total = 0;
            int sinDanos = 0;
            int averiadas = 0;
            int hundidas = 0;
            for (Nave nave : naves) {
                if (nave.getTipo().equals(tipo)) {
                    total++;
                    if (nave.getEstado() == EstadoNave.HUNDIDA) {
                        hundidas++;
                    } else if (nave.getEstado() == EstadoNave.AVERIADA) {
                        averiadas++;
                    } else {
                        sinDanos++;
                    }
                }
            }
            marcador.add(new ConteoNaves(tipo, total, sinDanos, averiadas, hundidas));
        }
        return marcador;
    }

    private List<Nave> buscarNaves(Tablero tablero) {
        List<Nave> naves = new ArrayList<>();
        for (int y = 0; y < TAMANO_TABLERO; y++) {
            for (int x = 0; x < TAMANO_TABLERO; x++) {
                Nave nave = tablero.buscarNaveEnCasilla(new Coordenadas(x, y));
                if (nave != null && !naves.contains(nave)) {
                    naves.add(nave);
                }
            }
        }
        return naves;
    }

    @Override
    public int obtenerNavesPendientes(Jugador jugador, String tipo) {
        return jugador.getTablero().contarNavesPendientes(tipo);
    }

    @Override
    public boolean estaFlotaCompleta(Jugador jugador) {
        return jugador.getTablero().estaFlotaCompleta();
    }

    @Override
    public boolean[][] obtenerCasillasOcupadas(Jugador jugador) {
        return jugador.getTablero().obtenerCasillasOcupadas();
    }

    @Override
    public boolean tableroConfirmado(Jugador jugador) {
        if (jugador == null || jugador.getTablero() == null) {
            return false;
        }
        return jugador.getTablero().estaConfirmado();
    }

    @Override
    public boolean tablerosConfirmados() {
        return tableroConfirmado(jugador1) && tableroConfirmado(jugador2);
    }

    @Override
    public void cambiarNombre(Jugador jugador, String nombre) {
        perfilDe(jugador).cambiarNombre(nombre);
        notificarObservadores();
    }

    @Override
    public void seleccionarColor(Jugador jugador, ColorJugador color) {
        perfilDe(jugador).seleccionarColor(color);
        notificarObservadores();
    }

    @Override
    public boolean confirmarPerfil(Jugador jugador) {
        boolean confirmado = perfilDe(jugador).confirmarPerfil();
        if (confirmado) {
            notificarObservadores();
        }
        return confirmado;
    }

    @Override
    public boolean haElegidoNombre(Jugador jugador) {
        return perfilDe(jugador).haElegidoNombre();
    }

    @Override
    public boolean haElegidoColor(Jugador jugador) {
        return perfilDe(jugador).haElegidoColor();
    }

    @Override
    public boolean hayNombreInvalido(Jugador jugador) {
        return perfilDe(jugador).hayNombreInvalido();
    }

    @Override
    public boolean hayColorInvalido(Jugador jugador) {
        return perfilDe(jugador).hayColorInvalido();
    }

    @Override
    public boolean perfilConfirmado(Jugador jugador) {
        return perfilDe(jugador).estaConfirmado();
    }

    private ConfiguracionPerfil perfilDe(Jugador jugador) {
        if (jugador == jugador1) {
            return perfil1;
        }
        return perfil2;
    }

    @Override
    public void abandonarPartida(Jugador jugador) {
        if (estado == EstadoPartida.FINALIZADA) {
            return;
        }
        limpiarUltimaAccion();
        jugador.abandonar();
        desertor = jugador;
        if (estado == EstadoPartida.EN_CURSO) {
            finalizarPartida(obtenerOponente(jugador));
        } else {
            estado = EstadoPartida.FINALIZADA;
        }
        notificarObservadores();
    }

    @Override
    public boolean hayAbandono() {
        return desertor != null;
    }

    @Override
    public boolean hayCodigoInvalido() {
        return codigoInvalido;
    }

    @Override
    public boolean hayPartidaLlena() {
        return partidaLlena;
    }
}
