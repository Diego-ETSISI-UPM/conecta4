package consola;

import servicios.Partida;

public class CLI {
    public void jugar(Partida partida, Vista vista) {
        vista.mostrar(partida.getTablero());
        int jugadas = partida.jugadasTotales();
        boolean terminado = false;
        while (jugadas > 0) {  //!terminado && jugadas>0
            int jugador;
            if (jugadas % 2 == 0) jugador = 1;
            else jugador = 2;
            int fila = partida.getTablero().getFilas();
            int columna = -1;
            while (fila == partida.getTablero().getFilas()) {
                    try {
                        columna = vista.pedirColumna(partida.getTablero());
                        //columna = vista.pedirColumna();
                        fila = partida.colocarFicha(columna, jugador);
                    }catch (Exception e){
                        System.out.println("-Debes ingresar una columna del 0 al 6- " + e);
                    }
            }
            vista.mostrar(partida.getTablero());
            jugadas--;
            System.out.println("\njugada " + (partida.getTablero().size() - jugadas) + ": jugó el " + jugador + " en columna " + columna + " fila " + fila);
            //terminado = partida.comprobarEstado(jugador, fila, columna);
            //if (terminado) System.out.println("Partida Finalizada");vista.mostrar(partida.getTablero());

        }

    }
}
