package modelo;

public class Tablero {
    private final int FILAS = 6;
    private final int COLUMNAS = 7;
    private Ficha[][] tablero = new Ficha[FILAS][COLUMNAS];

    public void colocarFicha(int fila, int columna, int jugador) {
        Ficha ficha = new Ficha(jugador);
        this.tablero[fila][columna] = ficha;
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
