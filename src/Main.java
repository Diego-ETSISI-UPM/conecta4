import consola.CLI;
import consola.Vista;
import servicios.Partida;

public class Main {
    public static void main(String[] args) {
        int partidas = 1;
        while (partidas > 0) {
            Partida partida = new Partida();
            Vista vista = new Vista();
            CLI juego = new CLI();
            juego.jugar(partida, vista);
            partidas--;
        }
        System.out.println("Partida Finalizada");
    }
}