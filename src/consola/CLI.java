package consola;

import servicios.Partida;

public class CLI {
    public void jugar(Partida partida, Vista vista) {
        int jugadas = partida.jugadasTotales();
        boolean terminado = false;
        while (!terminado && (jugadas > 0)) {
            int jugador;
            if (jugadas % 2 == 0) jugador = 1;
            else jugador = 2;
            int fila = partida.getTablero().getFilas();
            int columna = -1;
            while (fila == partida.getTablero().getFilas()) {
                columna = vista.pedirColumna();
                fila = partida.colocarFicha(columna, jugador);
            }
            vista.mostrar(partida.getTablero());
            jugadas--;
            System.out.println("\njugada " + (partida.getTablero().size() - jugadas) + ": jugó el " + jugador + " en columna " + columna + " fila " + fila);
            terminado = partida.comprobarEstado(jugador, fila, columna);
            if (terminado) vista.mostrar(partida.getTablero());
        }

    }
}
