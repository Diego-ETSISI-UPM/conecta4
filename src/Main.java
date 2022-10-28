import consola.CLI;
import consola.Vista;
import modelo.Tablero;
import servicios.Partida;

public class Main {

    public static void main(String[] args) {
        Tablero tablero = new Tablero();
        Partida partida = new Partida(tablero);
        Vista vista = new Vista();
        CLI juego = new CLI(partida, vista);
        juego.jugar();
    }
}
