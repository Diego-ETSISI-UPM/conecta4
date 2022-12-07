package es.upm.conecta4.modelo;

public class ComprobadorDeVictoria {
    private final int IGUALDADES = 3;

    public boolean comprobarHayGanador(Ficha[][] tablero, int jugador, int fila, int columna, int filasTotales, int columnasTotales) {
        boolean cuatroIguales;
        int[] horizontal = new int[columnasTotales];
        for (int pos = 0; pos < columnasTotales; pos++) {
            if (tablero[fila][pos] != null) horizontal[pos] = tablero[fila][pos].getJugador();
            else horizontal[pos] = 0;
        }
        cuatroIguales = comprobarGanadorEnLinea(horizontal, jugador);
        if (!cuatroIguales) {
            int[] vertical = new int[filasTotales];
            for (int pos = 0; pos < filasTotales; pos++) {
                if (tablero[pos][columna] != null)
                    vertical[pos] = tablero[pos][columna].getJugador();
                else vertical[pos] = 0;
            }
            cuatroIguales = comprobarGanadorEnLinea(vertical, jugador);
        }
        if (!cuatroIguales) cuatroIguales = comprobarGanadorDiagonalAscendente(tablero, jugador, fila, columna, filasTotales, columnasTotales);
        if (!cuatroIguales) cuatroIguales = comprobarGanadroDiagonalDescendente(tablero, jugador, fila, columna, filasTotales, columnasTotales);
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

    private boolean comprobarGanadorDiagonalAscendente(Ficha[][] tablero, int jugador, int fila, int columna, int filasTotales, int columnasTotales) {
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
        while (filaA < filasTotales && columnaA < columnasTotales && tablero[filaA][columnaA] != null) {
            if (tablero[filaA][columnaA].getJugador() == jugador) {
                filaA++;
                columnaA++;
                contador++;
                if (contador == IGUALDADES) {
                    return true;
                }
            } else filaA = filasTotales + 1;
        }
        return false;
    }

    private boolean comprobarGanadroDiagonalDescendente(Ficha[][] tablero, int jugador, int fila, int columna, int filasTotales, int columnasTotales) {
        int contador = 0;
        int filaA = fila - 1;
        int columnaA = columna + 1;
        while (filaA >= 0 && columnaA < columnasTotales && tablero[filaA][columnaA] != null) {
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
        while (filaA < filasTotales && columnaA >= 0 && tablero[filaA][columnaA] != null) {
            if (tablero[filaA][columnaA].getJugador() == jugador) {
                filaA++;
                columnaA--;
                contador++;
                if (contador == IGUALDADES) {
                    return true;
                }
            } else filaA = filasTotales + 1;
        }
        return false;
    }
}
