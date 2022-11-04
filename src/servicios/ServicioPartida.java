package servicios;

import modelo.Tablero;

public class ServicioPartida {
    private final Tablero tablero;

    public ServicioPartida(Tablero tablero) {
        this.tablero = tablero;
    }

    public Tablero getTablero() {
        return this.tablero;
    }

    public boolean hacerJugadaNueva(int columna) {
        return this.tablero.jugadaNueva(columna);
    }
    public void reiniciar(){
        this.tablero.borrar();
    }
}
