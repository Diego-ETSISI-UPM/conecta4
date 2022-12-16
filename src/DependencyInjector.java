import consola.CLI;
import consola.ManejadorError;
import consola.Vista;
import modelo.Tablero;
import modelo.Caretaker;
import servicios.ServicioPartida;

public class DependencyInjector {
    public void inject() {
        Caretaker caretaker = new Caretaker();
        Tablero tablero = new Tablero();
        Vista vista = new Vista(tablero);
        ServicioPartida partida = new ServicioPartida(tablero, caretaker);
        CLI juego = new CLI(partida, vista);
        ManejadorError manejadorError = new ManejadorError(juego, vista);
        manejadorError.manejadorErrores();
    }
}
