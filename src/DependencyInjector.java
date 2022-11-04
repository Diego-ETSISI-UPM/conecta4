import consola.CLI;
import consola.ManejadorError;
import consola.Vista;
import modelo.Tablero;
import servicios.ServicioPartida;

public class DependencyInjector {
    public void inject(){
        Tablero tablero = new Tablero();
        Vista vista = new Vista();
        ServicioPartida partida = new ServicioPartida(tablero);
        CLI juego = new CLI(partida, vista);
        ManejadorError manejadorError = new ManejadorError(juego,vista);
        manejadorError.manejadorErrores();
    }
}
