import consola.CLI;
import consola.Vista;
import servicios.Partida;

public class Main {
    public static void main(String[] args) {
            Partida partida = new Partida();
            Vista vista = new Vista();
            CLI juego = new CLI(partida, vista);
            juego.jugar();
        }
    }
