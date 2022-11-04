package consola;

import modelo.Tablero;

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

    public void mensajeIntroduce() {
        System.out.print("Introduce una columna [0-6]: ");
    }

    public void mensajeJugada(int jugada, int jugador, int columna, int fila) {
        System.out.println("\njugada " + jugada + ": jugo el jugador " + jugador + " en columna " + columna + " fila " + fila);
    }

    public void mensajeHayGanador(int jugador) {      //este metodo se llamaba mensajeFin, pero creo q se deberia llamara asi
        System.out.println("ha ganado el jugador: " + jugador);//porque deberiamos tener otro q se llamase mensajeNoHayGandor
    }
    public void mensajeNoHayGanador(){
        System.out.println("no hay ganador ");
    }

    public void mensajeColumnaLlena() {
        System.out.print("Columna llena!");
    }
    public void muestraMensaje(String mensaje){
        System.out.println(mensaje);
    }
}
