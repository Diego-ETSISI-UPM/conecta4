package es.upm.conecta4.modelo;

import java.util.ArrayList;

public class ComprobadorDeVictoria {
    private static final int IGUALDADES = 3;

    public static boolean comprobarHayGanador(Ficha[][] tablero, int jugador, int fila, int columna, int filasTotales, int columnasTotales) {
        return (comprobarGanadorEnLista(extraerFila(tablero, fila, columnasTotales), jugador) ||
                comprobarGanadorEnLista(extraerColumna(tablero, columna, filasTotales), jugador) ||
                comprobarGanadorEnLista(extraerDiagonalAscendente(tablero, fila, columna, filasTotales, columnasTotales), jugador) ||
                comprobarGanadorEnLista(extraerDiagonalDescendente(tablero, fila, columna, filasTotales, columnasTotales), jugador));
    }

    private static ArrayList<Ficha> extraerDiagonalDescendente(Ficha[][] tablero, int fila, int columna, int filasTotales, int columnasTotales) {
        ArrayList<Ficha> diagonalDescendente = new ArrayList<>();
        int suma = fila + columna;
        int filaA;
        int columnaA;
        if (suma >= filasTotales) {
            filaA = filasTotales - 1;
            columnaA = suma - (filasTotales - 1);
        } else {
            filaA = suma;
            columnaA = 0;
        }
        while (columnaA < columnasTotales && filaA >= 0) {
            if (tablero[filaA][columnaA] != null) diagonalDescendente.add(tablero[filaA][columnaA]);
            else diagonalDescendente.add(new Ficha(0, 0, 0, 0));
            filaA--;
            columnaA++;
        }
        return diagonalDescendente;
    }

    private static ArrayList<Ficha> extraerDiagonalAscendente(Ficha[][] tablero, int fila, int columna, int filasTotales, int columnasTotales) {
        ArrayList<Ficha> diagonalAscendente = new ArrayList<>();
        int filaA;
        int columnaA;
        if (fila >= columna) {
            filaA = fila - columna;
            columnaA = 0;
        } else {
            filaA = 0;
            columnaA = columna - fila;
        }
        while (columnaA < columnasTotales && filaA < filasTotales) {
            if (tablero[filaA][columnaA] != null) diagonalAscendente.add(tablero[filaA][columnaA]);
            else diagonalAscendente.add(new Ficha(0, 0, 0, 0));
            filaA++;
            columnaA++;
        }
        return diagonalAscendente;
    }

    private static ArrayList<Ficha> extraerFila(Ficha[][] tablero, int fila, int columnasTotales) {
        ArrayList<Ficha> horizontal = new ArrayList<>();
        for (int pos = 0; pos < columnasTotales; pos++) {
            if (tablero[fila][pos] != null) horizontal.add(tablero[fila][pos]);
            else horizontal.add(new Ficha(0, 0, 0, 0));
        }
        return horizontal;
    }

    private static ArrayList<Ficha> extraerColumna(Ficha[][] tablero, int columna, int filasTotales) {
        ArrayList<Ficha> vertical = new ArrayList<>();
        for (int pos = 0; pos < filasTotales; pos++) {
            if (tablero[pos][columna] != null) vertical.add(tablero[pos][columna]);
            else vertical.add(new Ficha(0, 0, 0, 0));
        }
        return vertical;
    }

    private static boolean comprobarGanadorEnLista(ArrayList<Ficha> tira, int jugador) {
        int contador = 0;
        int iguales = 0;
        int pos = 0;
        while (pos < (tira.size() - 1)) {
            if (tira.get(pos).getJugador() == tira.get(pos + 1).getJugador() && tira.get(pos).getJugador() == jugador) {
                contador++;
                if (contador > iguales) iguales++;
                if (iguales >= IGUALDADES) return true;
            } else contador = 0;
            pos++;
        }
        return false;
    }
}
