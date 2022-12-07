package es.upm.conecta4.modelo;

public class Tablero implements Memorable {
    //private final int IGUALDADES = 3;
    private final int FILAS_TOTALES = 6;
    private final int COLUMNAS_TOTALES = 7;
    private final Ficha[][] tablero;
    private Ficha lastFicha;
    private int jugadasHechas;
    private final ComprobadorDeVictoria comprobadorDeVictoria;
    private TableroObserver tableroObserver;

    public Tablero(){
        this.tablero = new Ficha[FILAS_TOTALES][COLUMNAS_TOTALES];
        this.jugadasHechas = 0;
        this.comprobadorDeVictoria = new ComprobadorDeVictoria();
    }

    public void setTableroObserver(TableroObserver tableroObserver) {
        this.tableroObserver = tableroObserver;
    }

    public int getJugadasHechas() {
        return this.jugadasHechas;
    }

    public boolean jugadaNueva(int columna) {
        int fila = this.encontrarFila(columna);
        int jugador = this.jugadorActual();
        if (fila == FILAS_TOTALES) return false;
        else {
            if (this.jugadasHechas < this.getJugadasTotales()) {
                this.jugadasHechas++;
                Ficha ficha = new Ficha(jugador, fila, columna, this.jugadasHechas);
                this.tablero[fila][columna] = ficha;
                lastFicha = ficha;
            }
            this.tableroObserver.mostrarEstado(this.tablero);
            this.tableroObserver.mostrarMensajeJugada(this.jugadasHechas, jugador, columna, fila);
            if (comprobarHayGanador(jugador, fila, columna)) {
                this.tableroObserver.mostrarMensajeGanador(jugador);
                this.borrar();
            }
            if (this.jugadasHechas == this.getJugadasTotales()) {
                this.tableroObserver.mostrarMensajeTableroLleno();
                this.borrar();
            }
            return true;
        }
    }

    private int encontrarFila(int columna) {
        int fila = 0;
        while (fila < FILAS_TOTALES && this.getFicha(fila, columna) != null) fila++;
        return fila;
    }

    private int jugadorActual() {
        if (this.jugadasHechas % 2 == 0) return 1;
        else return 2;
    }

    public boolean comprobarHayGanador(int jugador, int fila, int columna){
        return this.comprobadorDeVictoria.comprobarHayGanador(this.tablero, jugador, fila, columna);
    }
    /*
    public boolean comprobarHayGanador(int jugador, int fila, int columna) {
        boolean cuatro;
        int[] horizontal = new int[COLUMNAS_TOTALES];
        for (int pos = 0; pos < COLUMNAS_TOTALES; pos++) {
            if (this.getFicha(fila, pos) != null) horizontal[pos] = this.getJugadorEn(fila, pos);
            else horizontal[pos] = 0;
        }
        cuatro = comprobarGanadorEnLinea(horizontal, jugador);
        if (!cuatro) {
            int[] vertical = new int[FILAS_TOTALES];
            for (int pos = 0; pos < FILAS_TOTALES; pos++) {
                if (this.getFicha(pos, columna) != null)
                    vertical[pos] = this.getJugadorEn(pos, columna);
                else vertical[pos] = 0;
            }
            cuatro = comprobarGanadorEnLinea(vertical, jugador);
        }
        if (!cuatro) cuatro = comprobarGanadorDiagonalAscendente(jugador, fila, columna);
        if (!cuatro) cuatro = comprobarGanadroDiagonalDescendente(jugador, fila, columna);
        return cuatro;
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
        while (filaA < FILAS_TOTALES && columnaA < COLUMNAS_TOTALES && this.getFicha(filaA, columnaA) != null) {
            if (this.getFicha(filaA, columnaA).getJugador() == jugador) {
                filaA++;
                columnaA++;
                contador++;
                if (contador == IGUALDADES) {
                    return true;
                }
            } else filaA = FILAS_TOTALES + 1;
        }
        return false;
    }

    private boolean comprobarGanadroDiagonalDescendente(int jugador, int fila, int columna) {
        int contador = 0;
        int filaA = fila - 1;
        int columnaA = columna + 1;
        while (filaA >= 0 && columnaA < COLUMNAS_TOTALES && this.getFicha(filaA, columnaA) != null) {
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
        while (filaA < FILAS_TOTALES && columnaA >= 0 && this.getFicha(filaA, columnaA) != null) {
            if (this.getFicha(filaA, columnaA).getJugador() == jugador) {
                filaA++;
                columnaA--;
                contador++;
                if (contador == IGUALDADES) {
                    return true;
                }
            } else filaA = FILAS_TOTALES + 1;
        }
        return false;
    }

    private int getJugadorEn(int fila, int columna) {
        return this.tablero[fila][columna].getJugador();
    }
    */
    private Ficha getFicha(int fila, int columna) {
        return this.tablero[fila][columna];
    }

    public void borrar() {
        for (int fila = 0; fila < FILAS_TOTALES; fila++) {
            for (int columna = 0; columna < COLUMNAS_TOTALES; columna++) {
                tablero[fila][columna] = null;
            }
        }
        this.lastFicha = new Ficha(0, 0, 0, 0);
        this.jugadasHechas = 0;
        this.tableroObserver.mostrarEstado(this.tablero);
    }

    public Ficha getLastFicha() {
        return this.lastFicha;
    }

    public int getJugadasTotales() {
        return this.FILAS_TOTALES * this.COLUMNAS_TOTALES;
    }

    public int getColumnasTotales() {
        return this.COLUMNAS_TOTALES;
    }

    @Override
    public Memento createMemento() {
        return new Memento(this.tablero, this.lastFicha, this.jugadasHechas);
    }

    @Override
    public void restoreMemento(Memento memento) {
        for (int fila = 0; fila < FILAS_TOTALES; fila++) {
            for (int columna = 0; columna < COLUMNAS_TOTALES; columna++)
                this.tablero[fila][columna] = memento.getMementoTablero()[fila][columna];
        }
        this.jugadasHechas = memento.getMementoJugadasHechas();
        this.lastFicha = new Ficha(memento.getMementoLastFicha().getJugador(), memento.getMementoLastFicha().getFila(), memento.getMementoLastFicha().getColumna(), memento.getMementoLastFicha().getJugada());
        this.tableroObserver.mostrarEstado(this.tablero);
        this.tableroObserver.mostrarMensajeJugada(this.jugadasHechas, this.lastFicha.getJugador(), this.lastFicha.getColumna(), this.lastFicha.getFila());
    }

}
