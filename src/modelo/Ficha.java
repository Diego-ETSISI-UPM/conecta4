package modelo;

public class Ficha {
    private int jugador;
    private int fila;
    private int columna;

    public void colocar(int jugador, int fila, int columna) {

        this.jugador = jugador;
        this.fila = fila;
        this.columna = columna;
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
