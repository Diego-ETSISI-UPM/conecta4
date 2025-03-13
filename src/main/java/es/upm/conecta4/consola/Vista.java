package es.upm.conecta4.consola;

import es.upm.conecta4.modelo.Ficha;
import es.upm.conecta4.modelo.Tablero;
import es.upm.conecta4.modelo.TableroObserver;

public class Vista implements TableroObserver {
    public Vista() { //Tablero tablero
        //tablero.setTableroObserver(this);
    }

    @Override
    public void mostrarEstado(Ficha[][] tablero) {
        System.out.println("\n\tcolumnas:\t1\t2\t3\t4\t5\t6\t7");
        System.out.println("\t--\t--\t--\t--\t--\t--\t--\t--\t--\t--");
        for (int fila = 5; fila > -1; fila--) {
            System.out.print("\tfila: " + (fila + 1) + " ");
            for (int columna = 0; columna < 7; columna++) {
                Ficha ficha = tablero[fila][columna];
                if (ficha != null)
                    System.out.print("\t" + ficha.getJugador());
                else System.out.print("\t");
            }
            System.out.println();
        }
        System.out.println();
    }

    @Override
    public void mostrarMensajeTableroLleno() {
        System.out.println("partida completa");
    }

    @Override
    public void mostrarMensajeGanador(int jugador) {
        System.out.println("ha ganado el jugador: " + jugador);
    }

    @Override
    public void mostrarMensajeJugada(int jugada, int jugador, int columna, int fila) {
        System.out.println("\njugada " + jugada + ": jugada del jugador " + jugador + " en columna " + (columna + 1) + " fila " + (fila + 1));
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarComando(String comando) {
        System.out.print(comando + " >>");
    }

}
