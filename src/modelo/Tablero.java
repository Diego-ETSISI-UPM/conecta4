package modelo;

public class Tablero {
    private final int FILAS = 6;
    private final int COLUMNAS = 7;
    private final Ficha[][] tablero = new Ficha[FILAS][COLUMNAS];
    private Ficha lastFicha = new Ficha();
    private int jugada = 0;

    public void colocarFicha(int fila, int columna, int jugador) {

        Ficha ficha = new Ficha();
        ficha.colocar(jugador, fila, columna);
        this.tablero[fila][columna] = ficha;
        this.lastFicha = ficha;
        this.jugada++;
    }

    public int lastFichaJugador() {
        return this.lastFicha.getJugador();
    }

    public int getJugadaActual() {
        return jugada;
    }

    public int getFila() {
        return this.lastFicha.getFila();
    }

    public int getJugadas() {
        return jugada;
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

}
