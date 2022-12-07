package es.upm.conecta4.modelo;

public class ComprobadorDeVictoria {
    private final int IGUALDADES = 3;
    private final int FILAS_TOTALES = 6;
    private final int COLUMNAS_TOTALES = 7;

    public boolean comprobarHayGanador(Ficha[][] tablero, int jugador, int fila, int columna) {
        boolean cuatroIguales;
        int[] horizontal = new int[COLUMNAS_TOTALES];
        for (int pos = 0; pos < COLUMNAS_TOTALES; pos++) {
            if (tablero[fila][pos] != null) horizontal[pos] = tablero[fila][pos].getJugador();
            else horizontal[pos] = 0;
        }
        cuatroIguales = comprobarGanadorEnLinea(horizontal, jugador);
        if (!cuatroIguales) {
            int[] vertical = new int[FILAS_TOTALES];
            for (int pos = 0; pos < FILAS_TOTALES; pos++) {
                if (tablero[pos][columna] != null)
                    vertical[pos] = tablero[pos][columna].getJugador();
                else vertical[pos] = 0;
            }
            cuatroIguales = comprobarGanadorEnLinea(vertical, jugador);
        }
        if (!cuatroIguales) cuatroIguales = comprobarGanadorDiagonalAscendente(tablero, jugador, fila, columna);
        if (!cuatroIguales) cuatroIguales = comprobarGanadroDiagonalDescendente(tablero, jugador, fila, columna);
        return cuatroIguales;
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

    private boolean comprobarGanadorDiagonalAscendente(Ficha[][] tablero, int jugador, int fila, int columna) {
        int contador = 0;
        int filaA = fila - 1;
        int columnaA = columna - 1;
        while (filaA >= 0 && columnaA >= 0 && tablero[filaA][columnaA] != null) {
            if (tablero[filaA][columnaA].getJugador() == jugador) {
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
        while (filaA < FILAS_TOTALES && columnaA < COLUMNAS_TOTALES && tablero[filaA][columnaA] != null) {
            if (tablero[filaA][columnaA].getJugador() == jugador) {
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

    private boolean comprobarGanadroDiagonalDescendente(Ficha[][] tablero, int jugador, int fila, int columna) {
        int contador = 0;
        int filaA = fila - 1;
        int columnaA = columna + 1;
        while (filaA >= 0 && columnaA < COLUMNAS_TOTALES && tablero[filaA][columnaA] != null) {
            if (tablero[filaA][columnaA].getJugador() == jugador) {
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
        while (filaA < FILAS_TOTALES && columnaA >= 0 && tablero[filaA][columnaA] != null) {
            if (tablero[filaA][columnaA].getJugador() == jugador) {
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
}
