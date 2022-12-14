package es.upm.conecta4;

import es.upm.conecta4.consola.CLI;
import es.upm.conecta4.consola.ManejadorError;
import es.upm.conecta4.consola.Vista;
import es.upm.conecta4.modelo.Caretaker;
import es.upm.conecta4.modelo.Tablero;
import es.upm.conecta4.servicios.ServicioPartida;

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
