package modelo;

public class Tablero {
    private final int FILAS = 6;
    private final int COLUMNAS = 7;
    private final Ficha[][] tablero = new Ficha[FILAS][COLUMNAS];
    private Ficha ultimaFicha = new Ficha();
    private int jugada = 0;

    public int ultimoJugador() {
        return this.ultimaFicha.getJugador();
    }

    public int getJugadaActual() {
        return jugada;
    }

    public int getFila() {
        return this.ultimaFicha.getFila();
    }

    public Ficha getFicha(int fila, int columna) {
        return this.tablero[fila][columna];
    }

    public int jugadasTotales() {
        return this.FILAS * this.COLUMNAS;
    }

    public int getFilas() {
        return this.FILAS;
    }

    public int getColumnas() {
        return this.COLUMNAS;
    }

    public void colocarFicha(int fila, int columna, int jugador) {
        Ficha ficha = new Ficha();
        ficha.colocar(jugador, fila, columna);
        this.tablero[fila][columna] = ficha;
        this.ultimaFicha = ficha;
        this.jugada++;
    }
}
