package consola;

import modelo.Tablero;
import servicios.Partida;

import java.util.Random;
import java.util.Scanner;

public class CLI {
    private final Partida partida;
    private final Vista vista;

    public CLI(Partida partida, Vista vista) {
        this.partida = partida;
        this.vista = vista;
    }

    private int pedirColumna(Tablero tablero) {
        int columna;
        //this.vista.mostrar(tablero);
        Scanner teclado = new Scanner(System.in);
        do {
            this.vista.mensajeIntroduce();
            columna = teclado.nextInt();
        } while (columna < 0 || columna > 6);
        return columna;
    }

    private int pedirColumna() {
        Random rnd = new Random();
        return rnd.nextInt(0, 7);
    }

    public void jugar() {
        int columna = -1;
        boolean terminado = false;
        while (!terminado) {
            vista.mostrar(this.partida.getTablero());
            try {
                columna = pedirColumna(this.partida.getTablero());
            } catch (Exception e) {
                this.vista.validarColumnaNumerica(e);
            }
            terminado = partida.jugada(columna);
            this.vista.mensajePartida(this.partida.getTablero(), this.partida.getTablero().getJugadas(), this.partida.getTablero().lastFichaJugador(), columna, this.partida.getTablero().getFila());

            this.partida.deshacer();
            this.vista.mensajePartida(this.partida.getTablero(), this.partida.getTablero().getJugadas(), this.partida.getTablero().lastFichaJugador(), columna, this.partida.getTablero().getFila());

            this.partida.rehacer();
            this.vista.mensajePartida(this.partida.getTablero(), this.partida.getTablero().getJugadas(), this.partida.getTablero().lastFichaJugador(), columna, this.partida.getTablero().getFila());

        }
        this.vista.mostrar(this.partida.getTablero());
        this.vista.mensajeFin(this.partida.getTablero().jugador());
    }

}
