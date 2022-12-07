package es.upm.conecta4.servicios;

import es.upm.conecta4.modelo.Caretaker;
import es.upm.conecta4.modelo.Tablero;

import java.util.Random;

public class ServicioPartida {
    private final Tablero tablero;
    private final Caretaker caretaker;

    public ServicioPartida(Tablero tablero, Caretaker caretaker) {
        this.tablero = tablero;
        this.caretaker = caretaker;
    }

    public void hacerJugadaNueva(int columna) {
        if (!(columna >= 0 && columna < this.tablero.getColumnasTotales())) {
            throw new IllegalArgumentException("columna " + (columna + 1) + " no puede ser, debe estar entre 1 y " + this.tablero.getColumnasTotales());
        }
        if (!this.tablero.jugadaNueva(columna)) throw new IllegalArgumentException("columna " + columna + " llena");
        this.caretaker.addMemento(this.tablero.createMemento());
    }

    public void hacerJugadaNuevaEntrenamiento(int columna) {
        this.hacerJugadaNueva(columna);
        /*
        if (!(columna >= 0 && columna < this.tablero.getColumnas())) {
            throw new IllegalArgumentException("columna " + columna + " no es v�lida, debe ser entre 0 y " + (this.tablero.getColumnas() - 1));
        }
        if (!this.tablero.jugadaNueva(columna)) throw new IllegalArgumentException("columna " + columna + " llena");
        this.caretaker.addMemento(this.tablero.createMemento());
        */
        if (!this.tablero.comprobarHayGanador(this.tablero.getLastFicha().getJugador(), this.tablero.getLastFicha().getFila(), this.tablero.getLastFicha().getColumna())) {
            hacerJugadaNuevaAuto();
            this.caretaker.addMemento(this.tablero.createMemento());
        }
    }

    public void hacerJugadaNuevaAuto() {
        Random aleatorio = new Random();
        int columna = aleatorio.nextInt(0, 7);
        this.tablero.jugadaNueva(columna);
        this.caretaker.addMemento(this.tablero.createMemento());
    }

    public void modoDemo() {
        for (int jugada = 0; jugada < this.tablero.getJugadasTotales(); jugada++) {
            hacerJugadaNuevaAuto();
            if (this.tablero.comprobarHayGanador(this.tablero.getLastFicha().getJugador(), this.tablero.getLastFicha().getFila(), this.tablero.getLastFicha().getColumna())) {
                jugada = this.tablero.getJugadasTotales();
            }
        }
    }

    public void reiniciar() {
        this.tablero.borrar();
    }

    public void undo() {
        if (this.tablero.getJugadasHechas() == 1) reiniciar();
        else {
            this.tablero.restoreMemento(this.caretaker.getMemento(this.tablero.getJugadasHechas() - 2));
        }
    }

    public void redo() {
        this.tablero.restoreMemento(this.caretaker.getMemento(this.tablero.getJugadasHechas()));
    }

}
