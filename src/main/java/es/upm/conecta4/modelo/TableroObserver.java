package es.upm.conecta4.modelo;

public interface TableroObserver {
    void mostrarEstado(Ficha[][] tablero);

    void mostrarMensajeTableroLleno();

    void mostrarMensajeGanador(int jugador);

    void mostrarMensajeJugada(int jugada, int jugador, int columna, int fila);
}
