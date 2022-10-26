package consola;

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

    private int pedirColumna() {
        int columna;
        Scanner teclado = new Scanner(System.in);
        do {
            this.vista.mensajeIntroduce();
            columna = teclado.nextInt();
        } while (columna < 0 || columna > 6);
        return columna;
    }

    private int pedirColumnaAuto() {
        Random rnd = new Random();
        return rnd.nextInt(0, 7);
    }

    public void jugar() {
        int columna = -1;
        boolean terminado = false;
        while (!terminado) {
            vista.mostrar(this.partida.getTablero());
            try {
                columna = pedirColumna();
            } catch (Exception e) {
                this.vista.validarColumnaNumerica(e);
            }
            terminado = partida.jugada(columna);
            this.vista.mensajePartida( this.partida.getTablero().getJugadas(), this.partida.getTablero().lastFichaJugador(), columna, this.partida.getTablero().getFila());

            if (!terminado) terminado = partida.jugada(pedirColumnaAuto());
            this.vista.mensajePartida( this.partida.getTablero().getJugadas(), this.partida.getTablero().lastFichaJugador(), columna, this.partida.getTablero().getFila());

            this.partida.deshacer();
            this.vista.mensajePartida( this.partida.getTablero().getJugadas(), this.partida.getTablero().lastFichaJugador(), columna, this.partida.getTablero().getFila());

            this.partida.rehacer();
            this.vista.mensajePartida( this.partida.getTablero().getJugadas(), this.partida.getTablero().lastFichaJugador(), columna, this.partida.getTablero().getFila());

        }
        this.vista.mostrar(this.partida.getTablero());
        this.vista.mensajeFin(this.partida.getTablero().lastFichaJugador());
    }

}
