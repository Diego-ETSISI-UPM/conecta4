package consola;

import modelo.Tablero;

import java.util.Random;
import java.util.Scanner;

public class Vista {
    public void mostrar(Tablero tablero) {
        System.out.println("\n\tcolumnas:\t0\t1\t2\t3\t4\t5\t6\t");
        System.out.println("\t--\t--\t--\t--\t--\t--\t--\t--\t--\t--");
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
        System.out.println();
    }
    public int pedirColumna(Tablero tablero) {
        int columna;
        mostrar(tablero);
        Scanner teclado = new Scanner(System.in);
        do {
            System.out.print("Introduce una columna [0-6]: ");
            columna = teclado.nextInt();
        } while (columna < 0 || columna > 6);
        return columna;
    }

    public int pedirColumna() {
        Random rnd = new Random();
        return rnd.nextInt(0, 7);
    }
    public void mensajePartida(Tablero tablero,int jugadas,int jugador,int columna,int fila){
        System.out.println("\njugada " + (tablero.size() - jugadas) + ": jugo el jugador " + jugador + " en columna " + columna + " fila " + fila);
    }
    public void validarColumnaNumerica(Exception e){
        System.out.println("Solo vale una columna de 0 a 6: " + e);
    }

}
