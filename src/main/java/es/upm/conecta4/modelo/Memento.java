package es.upm.conecta4.modelo;

public class Memento {

    private final int FILAS = 6;
    private final int COLUMNAS = 7;
    private final Ficha[][] tablero;
    private final int jugadasHechas;
    private final Ficha lastFicha;

    public Memento(Ficha[][] tablero, Ficha lastFicha, int jugadasHechas) {
        this.tablero = new Ficha[FILAS][COLUMNAS];
        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) this.tablero[fila][columna] = tablero[fila][columna];
        }
        this.lastFicha = new Ficha(lastFicha.getJugador(), lastFicha.getFila(), lastFicha.getColumna(), lastFicha.getJugada());
        this.jugadasHechas = jugadasHechas;
    }

    public Ficha[][] getMementoTablero() {
        return this.tablero;
    }

    public Ficha getMementoLastFicha() {
        return this.lastFicha;
    }

    public int getMementoJugadasHechas() {
        return this.jugadasHechas;
    }
}
