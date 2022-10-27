package consola;

import servicios.Partida;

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

    public void jugar() {
        int columna = -1;
        while (this.partida.getTablero().getJugadaActual() < this.partida.getTablero().jugadasTotales()) {
            vista.mostrar(this.partida.getTablero());

            try {
                columna = pedirColumna();
                //partida.jugada(columna);

            } catch (Exception e) {
                this.vista.validarColumnaNumerica(e);
            }
            partida.jugada(columna);

            this.vista.mensajePartida(this.partida.getTablero().getJugadaActual(), this.partida.getTablero().lastFichaJugador(), columna, this.partida.getTablero().getFila());

        }
        this.vista.mostrar(this.partida.getTablero());
    }

}
