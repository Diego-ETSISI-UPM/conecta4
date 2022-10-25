package modelo;

public class Tablero {
    private final int FILAS = 6;
    private final int COLUMNAS = 7;
    private final Ficha[][] tablero = new Ficha[FILAS][COLUMNAS];
    private Ficha lastFicha = new Ficha();
    private int jugada = 0;

    public void colocarFicha(int fila, int columna, int jugador) {
        Ficha ficha = new Ficha();
        ficha.colocar(jugador, fila, columna, jugada);
        this.tablero[fila][columna] = ficha;
        lastFicha = ficha;
        jugada++;
    }

    public int lastFichaJugador() {
        return this.lastFicha.getJugador();
    }

    public int lastFichaFila() {
        return this.lastFicha.getFila();
    }

    public int lastFichaColumna() {
        return this.lastFicha.getColumna();
    }

    public void deshacer() {
        this.tablero[this.lastFicha.getFila()][this.lastFicha.getColumna()] = null;
        jugada--;
    }

    public void rehacer() {
        this.tablero[this.lastFicha.getFila()][this.lastFicha.getColumna()] = lastFicha;
        jugada++;
    }

    public int getJugadas() {
        return jugada;
    }

    public int jugador() {
        if (jugada % 2 == 0) return 1;
        else return 2;
    }

    public int getFila() {
        return this.lastFicha.getFila();
    }

    public Ficha getFicha(int fila, int columna) {
        return this.tablero[fila][columna];
    }

    public int size() {
        return this.FILAS * this.COLUMNAS;
    }

    public int getFilas() {
        return this.FILAS;
    }

    public int getColumnas() {
        return this.COLUMNAS;
    }

    public int getJugadorEn(int fila, int columna) {
        return this.tablero[fila][columna].getJugador();
    }

}
