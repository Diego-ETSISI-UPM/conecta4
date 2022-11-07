package modelo;

public class Tablero {
    private final int IGUALDADES = 3;
    private final int FILAS = 6;
    private final int COLUMNAS = 7;
    private Ficha[][] tablero;
    private Ficha lastFicha;
    private int jugadasHechas;

    public Tablero() {
        this.tablero = new Ficha[FILAS][COLUMNAS];
        this.lastFicha = new Ficha(0,0,0,0);
        this.jugadasHechas = 0;
    }
    public void borrar() {
       this.tablero = new Ficha[FILAS][COLUMNAS];
        this.lastFicha = new Ficha(0,0,0,0);
        this.jugadasHechas = 0;
    }

    public boolean comprobarColumnaLlena(int columna) {
        int fila = 0;
        while (fila < this.getFilas()) {
            if (this.getFicha(fila, columna) == null) {
                return false;
            }
            fila++;
        }
        return true;
    }

    public boolean jugadaNueva(int columna) {
        if (!(columna >= 0 && columna < COLUMNAS)) {
            throw new IllegalArgumentException("columna " + columna + " no es válida, debe ser entre 0 y " + (COLUMNAS - 1));
        }
        if (comprobarColumnaLlena(columna)) {
            throw new IllegalArgumentException("columna " + columna + " llena");
        }
        if (this.getJugadasHechas() < this.getJugadasTotales()) {
            int jugador;
            if (this.getJugadasHechas() % 2 == 0) jugador = 1;
            else jugador = 2;
            int fila = this.colocarFicha(columna, jugador);
            if(this.jugadasHechas == this.getJugadasTotales() ) return true;
            return this.comprobarEstado(jugador, fila, columna);
        } else return true;
    }

    public int colocarFicha(int columna, int jugador) {
        int fila = this.getFilas();
        int filaA = 0;
        while (filaA < this.getFilas()) {
            if (this.getFicha(filaA, columna) == null) {
                fila = filaA;
                this.jugadasHechas++;
                Ficha ficha = new Ficha(jugador, fila, columna, this.jugadasHechas);
                this.tablero[fila][columna] = ficha;
                lastFicha = ficha;
                return fila;
            }
            filaA++;
        }
        if (filaA == this.getFilas()) return filaA - 1;
        else return fila;
    }


    private boolean comprobarGanadorEnLinea(int[] array, int jugador) {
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
        return false;
    }

    private boolean comprobarGanadorDiagonalAscendente(int jugador, int fila, int columna) {
        int contador = 0;
        int filaA = fila - 1;
        int columnaA = columna - 1;
        while (filaA >= 0 && columnaA >= 0 && this.getFicha(filaA, columnaA) != null) {
            if (this.getFicha(filaA, columnaA).getJugador() == jugador) {
                filaA--;
                columnaA--;
                contador++;
                if (contador == IGUALDADES) {
                    return true;
                }
            } else filaA = -1;
        }
        filaA = fila + 1;
        columnaA = columna + 1;
        while (filaA < this.getFilas() && columnaA < this.getColumnas() && this.getFicha(filaA, columnaA) != null) {
            if (this.getFicha(filaA, columnaA).getJugador() == jugador) {
                filaA++;
                columnaA++;
                contador++;
                if (contador == IGUALDADES) {
                    return true;
                }
            } else filaA = this.getFilas() + 1;
        }
        return false;
    }

    private boolean comprobarGanadorDiagonalDescendente(int jugador, int fila, int columna) {
        int contador = 0;
        int filaA = fila - 1;
        int columnaA = columna + 1;
        while (filaA >= 0 && columnaA < this.getColumnas() && this.getFicha(filaA, columnaA) != null) {
            if (this.getFicha(filaA, columnaA).getJugador() == jugador) {
                filaA--;
                columnaA++;
                contador++;
                if (contador == IGUALDADES) {
                    return true;
                }
            } else filaA = -1;
        }
        filaA = fila + 1;
        columnaA = columna - 1;
        while (filaA < this.getFilas() && columnaA >= 0 && this.getFicha(filaA, columnaA) != null) {
            if (this.getFicha(filaA, columnaA).getJugador() == jugador) {
                filaA++;
                columnaA--;
                contador++;
                if (contador == IGUALDADES) {
                    return true;
                }
            } else filaA = this.getFilas() + 1;
        }
        return false;
    }

    public boolean comprobarEstado(int jugador, int fila, int columna) {
        boolean cuatro;
        int[] horizontal = new int[this.getColumnas()];
        for (int pos = 0; pos < this.getColumnas(); pos++) {
            if (this.getFicha(fila, pos) != null) horizontal[pos] = this.getJugadorEn(fila, pos);
            else horizontal[pos] = 0;
        }
        cuatro = comprobarGanadorEnLinea(horizontal, jugador);
        if (!cuatro) {
            int[] vertical = new int[this.getFilas()];
            for (int pos = 0; pos < this.getFilas(); pos++) {
                if (this.getFicha(pos, columna) != null)
                    vertical[pos] = this.getJugadorEn(pos, columna);
                else vertical[pos] = 0;
            }
            cuatro = comprobarGanadorEnLinea(vertical, jugador);
        }
        if (!cuatro) cuatro = comprobarGanadorDiagonalAscendente(jugador, fila, columna);
        if (!cuatro) cuatro = comprobarGanadorDiagonalDescendente(jugador, fila, columna);
        return cuatro;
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

    public Ficha getFicha(int fila, int columna) {
        return this.tablero[fila][columna];
    }

    public int getJugadorEn(int fila, int columna) {
        return this.tablero[fila][columna].getJugador();
    }

    public int getJugadasHechas() {
        return this.jugadasHechas;
    }

    public int getJugadasTotales() {
        return this.FILAS * this.COLUMNAS;
    }

    public int getFilas() {
        return this.FILAS;
    }

    public int getColumnas() {
        return this.COLUMNAS;
    }
}
