package consola;

import servicios.Partida;

public class CLI {
    private final Partida partida;
    private final Vista vista;

    public CLI(Partida partida, Vista vista) {
        this.partida = partida;
        this.vista = vista;
    }

    public void jugar() {
        int jugadas = this.partida.jugadasTotales();
        //boolean terminado = false;
        while (jugadas > 0) { //(!terminado && (jugadas > 0))
            int jugador;
            if (jugadas % 2 == 0) jugador = 1;
            else jugador = 2;
            int fila = this.partida.getTablero().getFilas();
            int columna = -1;
            while (fila == this.partida.getTablero().getFilas()) {
                //columna = vista.pedirColumna();
                try {
                    columna = this.vista.pedirColumna(this.partida.getTablero());
                    fila = this.partida.colocarFicha(columna, jugador);
                } catch (Exception e) {
                    this.vista.validarColumnaNumerica(e);
                }
            }
            this.vista.mostrar(this.partida.getTablero());
            jugadas--;
            this.vista.mensajePartida(this.partida.getTablero(),jugadas,jugador,columna,fila);
            //terminado = partida.comprobarEstado(jugador, fila, columna);
            //if (terminado) vista.mostrar(partida.getTablero());
        }
    }
}
