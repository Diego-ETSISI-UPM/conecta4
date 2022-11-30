package es.upm.conecta4.modelo;

public class Ficha {
    private final int jugador;
    private final int fila;
    private final int columna;
    private final int jugada;

    public Ficha(int jugador, int fila, int columna, int jugada) {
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

    public int getJugada() {
        return this.jugada;
    }
}
