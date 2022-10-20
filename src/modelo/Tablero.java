package modelo;

public class Tablero {
    final int filas = 6;
    final int columnas = 7;
    Ficha[][] tablero = new Ficha[filas][columnas];

    public void colocarFicha(int fila, int columna, int jugador) {
        Ficha ficha = new Ficha(jugador);
        this.tablero[fila][columna] = ficha;
    }

    public Ficha getFicha(int fila, int columna) {
        return this.tablero[fila][columna];
    }

    public int size() {
        return this.filas * this.columnas;
    }

    public int getFilas() {
        return this.filas;
    }

    public int getColumnas() {
        return this.columnas;
    }

    public int getJugadorEn(int fila, int columna) {
        return this.tablero[fila][columna].getJugador();
    }

}
