package consola;

import modelo.Tablero;

import java.awt.*;
import java.util.Random;
import java.util.Scanner;

public class Vista {
    public int pedirColumna(Tablero tablero) {
        int columna;
        Scanner teclado = new Scanner(System.in);
        do {
            System.out.print("Ingrece una ficha en cualquier columna del 0 al 6: ");
            columna = teclado.nextInt();
        } while (columna < 0 || columna > 6);
        mostrar(tablero);
        return columna;
    }

    public int pedirColumna() {
        Random rnd = new Random();
        return rnd.nextInt(0, 7);
    }

    public void mostrar(Tablero tablero) {
        System.out.println("\nCONECTA4_1");
        System.out.println("\n\tcolumnas:\t0\t1\t2\t3\t4\t5\t6\t");
        System.out.println("\t--\t--\t--\t--\t--\t--\t--\t--\t--");
        int filas = tablero.getFilas();
        int columnas = tablero.getColumnas();
        for (int fila = filas - 1; fila > -1; fila--) {
            System.out.print("\tfila: " + fila + " ");
            for (int columna = 0; columna < columnas; columna++) {
                if (tablero.getFicha(fila, columna) != null)
                    System.out.print("\t" + tablero.getFicha(fila, columna).getJugador());
                else System.out.print("\t");
            }
            System.out.println();
        }
        System.out.println("\t--\t--\t--\t--\t--\t--\t--\t--\t--");
    }
}
