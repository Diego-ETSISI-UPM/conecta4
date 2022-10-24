package servicios;

import modelo.Tablero;

public class Partida {
    private final Tablero tablero;

    public Partida(Tablero tablero) {
        this.tablero = tablero;
    }

    private final int IGUALDADES = 3;


    public boolean jugada(int columna) {
        boolean terminado = false;
        if (this.tablero.getJugadas() < jugadasTotales() && -1 < columna && columna < this.tablero.getColumnas()) {
            int jugador = 0;
            if (this.tablero.getJugadas() % 2 == 0) jugador = 1;
            else jugador = 2;
            int fila = this.tablero.getFilas();
            while (fila == this.tablero.getFilas() && fila != this.tablero.getFilas() - 1) {
                fila = colocarFicha(columna, jugador);
            }
            terminado = comprobarEstado(jugador, fila, columna);
            return terminado;
        } else return true;
    }

    public void deshacer(){
        this.tablero.deshacer();
        comprobarEstado(this.tablero.lastFichaJugador(), this.tablero.lastFichaFila(), this.tablero.lastFichaColumna());
    }

    public void rehacer(){
        this.tablero.rehacer();
        comprobarEstado(this.tablero.lastFichaJugador(), this.tablero.lastFichaFila(), this.tablero.lastFichaColumna());
    }

    public Tablero getTablero() {
        return this.tablero;
    }

    private int jugadasTotales() {
        return this.tablero.size();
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

    private boolean comprobarL(int[] array, int jugador) {
        int contador = 0;
        int iguales = 0;
        int pos = 0;
        while (pos < array.length - 1) {
            if (array[pos] == array[pos + 1] && array[pos] == jugador) {
                contador++;
                if (contador > iguales) iguales++;
            } else contador = 0;
            if (iguales >= IGUALDADES) return true;
            pos++;
        }
        //System.out.println("igualdades = " + iguales);
        return false;
    }

    private boolean comprobarDA(int jugador, int fila, int columna) {
        int contador = 0;
        int filaA = fila - 1;
        int columnaA = columna - 1;
        while (filaA >= 0 && columnaA >= 0 && this.tablero.getFicha(filaA, columnaA) != null) {
            if (this.tablero.getFicha(filaA, columnaA).getJugador() == jugador) {
                filaA--;
                columnaA--;
                contador++;
                if (contador == IGUALDADES) {
                    //System.out.println("cuatro en diagonal A");
                    return true;
                }
            } else filaA = -1;
        }
        filaA = fila + 1;
        columnaA = columna + 1;
        while (filaA < this.tablero.getFilas() && columnaA < this.tablero.getColumnas() && this.tablero.getFicha(filaA, columnaA) != null) {
            if (this.tablero.getFicha(filaA, columnaA).getJugador() == jugador) {
                filaA++;
                columnaA++;
                contador++;
                if (contador == IGUALDADES) {
                    //System.out.println("cuatro en diagonal A");
                    return true;
                }
            } else filaA = this.tablero.getFilas() + 1;
        }
        return false;
    }

    private boolean comprobarDD(int jugador, int fila, int columna) {
        int contador = 0;
        int filaA = fila - 1;
        int columnaA = columna + 1;
        while (filaA >= 0 && columnaA < this.tablero.getColumnas() && this.tablero.getFicha(filaA, columnaA) != null) {
            if (this.tablero.getFicha(filaA, columnaA).getJugador() == jugador) {
                filaA--;
                columnaA++;
                contador++;
                if (contador == IGUALDADES) {
                    //System.out.println("cuatro en diagonal D");
                    return true;
                }
            } else filaA = -1;
        }
        filaA = fila + 1;
        columnaA = columna - 1;
        while (filaA < this.tablero.getFilas() && columnaA >= 0 && this.tablero.getFicha(filaA, columnaA) != null) {
            if (this.tablero.getFicha(filaA, columnaA).getJugador() == jugador) {
                filaA++;
                columnaA--;
                contador++;
                if (contador == IGUALDADES) {
                    //System.out.println("cuatro en diagonal D");
                    return true;
                }
            } else filaA = this.tablero.getFilas() + 1;
        }
        return false;
    }

    private boolean comprobarEstado(int jugador, int fila, int columna) {
        boolean cuatro;
        int[] horizontal = new int[this.tablero.getColumnas()];
        //System.out.print("fila " + fila + ":  ");
        for (int pos = 0; pos < this.tablero.getColumnas(); pos++) {
            if (this.tablero.getFicha(fila, pos) != null) horizontal[pos] = this.tablero.getJugadorEn(fila, pos);
            else horizontal[pos] = 0;
            //System.out.print(horizontal[pos] + " ");
        }
        cuatro = comprobarL(horizontal, jugador);
        if (!cuatro) {
            int[] vertical = new int[this.tablero.getFilas()];
            //System.out.print("columna " + columna + ":  ");
            for (int pos = 0; pos < this.tablero.getFilas(); pos++) {
                if (this.tablero.getFicha(pos, columna) != null)
                    vertical[pos] = this.tablero.getJugadorEn(pos, columna);
                else vertical[pos] = 0;
                //System.out.print(vertical[pos] + " ");
            }
            cuatro = comprobarL(vertical, jugador);
        }
        if (!cuatro) cuatro = comprobarDA(jugador, fila, columna);
        if (!cuatro) cuatro = comprobarDD(jugador, fila, columna);
        //System.out.println("\tvictoria de " + jugador + " = " + cuatro);
        //System.out.println();
        return cuatro;
    }

}
