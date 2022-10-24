package modelo;

public class Ficha {
    private int jugador;
    private int fila;
    private int columna;

    private int jugada;

    public void colocar(int jugador, int fila, int columna, int jugada) {
        this.jugador = jugador;
        this.fila = fila;
        this.columna = columna;
        this.jugada = jugada;
    }

    public int getJugador() {
        return this.jugador;
    }

    public int getFila() {
        return this.fila;
    }

    public int getColumna() {
        return this.columna;
    }

}
