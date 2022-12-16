package es.upm.conecta4.modelo;

public class Tablero implements Memorable {
    private final int FILAS_TOTALES = 6;
    private final int COLUMNAS_TOTALES = 7;
    private final Ficha[][] tablero;
    private final ComprobadorDeVictoria comprobadorDeVictoria;
    private Ficha lastFicha;
    private int jugadasHechas;
    private TableroObserver tableroObserver;

    public Tablero() {
        this.tablero = new Ficha[FILAS_TOTALES][COLUMNAS_TOTALES];
        this.jugadasHechas = 0;
        this.comprobadorDeVictoria = new ComprobadorDeVictoria();
    }

    public void setTableroObserver(TableroObserver tableroObserver) {
        this.tableroObserver = tableroObserver;
    }

    public int getJugadasHechas() {
        return this.jugadasHechas;
    }

    public boolean almacenarJugadaNueva(int columna) {
        int fila = this.encontrarFila(columna);
        int jugador = this.getJugadorActual();
        if (fila == FILAS_TOTALES) return false;
        else {
            if (this.jugadasHechas < this.getJugadasTotales()) {
                this.jugadasHechas++;
                Ficha ficha = new Ficha(jugador, fila, columna, this.jugadasHechas);
                this.tablero[fila][columna] = ficha;
                lastFicha = ficha;
            }
            this.tableroObserver.mostrarEstado(this.tablero);
            this.tableroObserver.mostrarMensajeJugada(this.jugadasHechas, jugador, columna, fila);
            if (comprobarHayGanador(jugador, fila, columna)) {
                this.tableroObserver.mostrarMensajeGanador(jugador);
                this.borrar();
            }
            if (this.jugadasHechas == this.getJugadasTotales()) {
                this.tableroObserver.mostrarMensajeTableroLleno();
                this.borrar();
            }
            return true;
        }
    }

    private int encontrarFila(int columna) {
        int fila = 0;
        while (fila < FILAS_TOTALES && this.getFicha(fila, columna) != null) fila++;
        return fila;
    }

    private int getJugadorActual() {
        if (this.jugadasHechas % 2 == 0) return 1;
        else return 2;
    }

    public boolean comprobarHayGanador(int jugador, int fila, int columna) {
        return this.comprobadorDeVictoria.comprobarHayGanador(this.tablero, jugador, fila, columna, FILAS_TOTALES, COLUMNAS_TOTALES);
    }

    private Ficha getFicha(int fila, int columna) {
        return this.tablero[fila][columna];
    }

    public void borrar() {
        //TODO Arrays.fill(tablero,null);
        for (int fila = 0; fila < FILAS_TOTALES; fila++) {
            //TODO Arrays.fill(tablero[fila],null);
            for (int columna = 0; columna < COLUMNAS_TOTALES; columna++) {
                tablero[fila][columna] = null;
            }
        }
        this.lastFicha = new Ficha(0, 0, 0, 0);
        this.jugadasHechas = 0;
        this.tableroObserver.mostrarEstado(this.tablero);
    }

    public Ficha getLastFicha() {
        return this.lastFicha;
    }

    public int getJugadasTotales() {
        return this.FILAS_TOTALES * this.COLUMNAS_TOTALES;
    }

    public int getColumnasTotales() {
        return this.COLUMNAS_TOTALES;
    }

    @Override
    public Memento createMemento() {
        return new Memento(this.tablero, this.lastFicha, this.jugadasHechas);
    }

    @Override
    public void restoreMemento(Memento memento) {
        for (int fila = 0; fila < FILAS_TOTALES; fila++) {
            for (int columna = 0; columna < COLUMNAS_TOTALES; columna++)
                this.tablero[fila][columna] = memento.getMementoTablero()[fila][columna];
        }
        this.jugadasHechas = memento.getMementoJugadasHechas();
        this.lastFicha = new Ficha(memento.getMementoLastFicha().getJugador(), memento.getMementoLastFicha().getFila(), memento.getMementoLastFicha().getColumna(), memento.getMementoLastFicha().getJugada());
        this.tableroObserver.mostrarEstado(this.tablero);
        this.tableroObserver.mostrarMensajeJugada(this.jugadasHechas, this.lastFicha.getJugador(), this.lastFicha.getColumna(), this.lastFicha.getFila());
    }

}
