package servicios;

import modelo.Tablero;

public class Partida {
    private final Tablero tablero;

    public Partida(Tablero tablero) {
        this.tablero = tablero;
    }

    public void jugada(int columna) {
        if (this.tablero.getJugadaActual() < jugadasTotales() && -1 < columna && columna < this.tablero.getColumnas()) {
            int jugador;
            if (this.tablero.getJugadaActual() % 2 == 0) jugador = 1;
            else jugador = 2;
            this.colocarFicha(columna, jugador);
        }
    }

    public Tablero getTablero() {
        return this.tablero;
    }

    private int jugadasTotales() {
        return this.tablero.jugadasTotales();
    }

    private int colocarFicha(int columna, int jugador) {
        int fila = this.tablero.getFilas();
        int filaA;
        for(filaA = 0; filaA < this.tablero.getFilas(); ++filaA) {
            if (this.tablero.getFicha(filaA, columna) == null) {
                this.tablero.colocarFicha(filaA, columna, jugador);
                return filaA;
            }
        }

        System.out.println("Columna " + columna + " llena");
        if (filaA == this.tablero.getFilas()) {
            return filaA - 1;
        } else {
            return fila;
        }
    }

}
