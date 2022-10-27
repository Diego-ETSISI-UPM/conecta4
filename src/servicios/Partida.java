package servicios;

import modelo.Tablero;

public class Partida {
    private final Tablero tablero;

    public Partida(Tablero tablero) {
        this.tablero = tablero;
    }

    public void jugada(int columna) {
        if (this.tablero.getJugadas() < this.tablero.jugadasTotales() && -1 < columna && columna < this.tablero.getColumnas()) {
            int jugador;
            if (this.tablero.getJugadas() % 2 == 0) jugador = 1;
            else jugador = 2;
            int fila = this.tablero.getFilas();
            while (fila == this.tablero.getFilas() && fila != this.tablero.getFilas() - 1) {
                fila = colocarFicha(columna, jugador);
            }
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
        int filaA = 0;
        while (filaA < this.tablero.getFilas()) {
            if (this.tablero.getFicha(filaA, columna) == null) {
                this.tablero.colocarFicha(filaA, columna, jugador);
                fila = filaA;
                return fila;
            }
            filaA++;
        }
        System.out.println("Columna " + columna + " llena");
        if (filaA == this.tablero.getFilas()) return filaA - 1;
        else return fila;
    }

}
