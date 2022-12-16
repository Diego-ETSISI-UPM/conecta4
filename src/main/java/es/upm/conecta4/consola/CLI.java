package es.upm.conecta4.consola;

import es.upm.conecta4.servicios.ServicioPartida;

import java.util.Scanner;

public class CLI {
    private static final String DELIMITER_ANY_WHITE_SPACE = "\\s";
    private final static String COMANDO = "COMANDO";
    private final static String AYUDA = "?";
    private final static String BASICO = "B";
    private final static String ENTRENAMIENTO = "E";
    private final static String DEMO = "D";
    private final static String UNDO = "U";
    private final static String REDO = "RE";
    private final static String RESET = "R";
    private final static String SALIR = "S";
    private final ServicioPartida partida;
    private final Vista vista;

    public CLI(ServicioPartida partida, Vista vista) {
        this.partida = partida;
        this.vista = vista;
    }

    private void help() {
        this.vista.mostrarMensaje(CLI.AYUDA + "\t\t\t:Muestra la ayuda");
        this.vista.mostrarMensaje(CLI.BASICO + " <columna>\t:Jugada en modo 1vs1");
        this.vista.mostrarMensaje(CLI.ENTRENAMIENTO + " <columna>\t:Jugada en modo entrenamiento");
        this.vista.mostrarMensaje(CLI.DEMO + "\t\t\t:Demo del juego");
        this.vista.mostrarMensaje(CLI.UNDO + "\t\t\t:Vuelve al estado anterior");
        this.vista.mostrarMensaje(CLI.REDO + "\t\t\t:Vuelve al estado posterior");
        this.vista.mostrarMensaje(CLI.RESET + "\t\t\t:Resetea el tablero");
        this.vista.mostrarMensaje(CLI.SALIR + "\t\t\t:Salir del juego");
        Scanner scanner = new Scanner(System.in);
        this.leerComando(scanner);
    }

    private void jugarBasic(Scanner scanner) {
        int columna = scanner.nextInt();
        this.partida.hacerJugadaNueva(columna - 1);
        this.leerComando(scanner);
    }

    private void jugarTraining(Scanner scanner) {
        int columna = scanner.nextInt();
        this.partida.hacerJugadaNuevaEntrenamiento(columna - 1);
        this.leerComando(scanner);
    }

    private void jugarDemo() {
        this.partida.jugarModoDemo();
    }

    private void undo() {
        this.partida.undo();
    }

    private void redo() {
        this.partida.redo();
    }

    private void reset() {
        this.partida.reiniciar();
    }

    private void parar() {
        this.vista.mostrarMensaje("Hasta pronto");
         System.exit(0);
    }

    public void procesarComando() {
        this.help();
        Scanner entrada = new Scanner(System.in).useDelimiter(CLI.DELIMITER_ANY_WHITE_SPACE);
        String comando;
        do {
            comando = leerComando(entrada);
        } while (!CLI.SALIR.equalsIgnoreCase(comando));
        this.parar();
    }

    public String leerComando(Scanner scanner) {
        this.vista.mostrarComando(CLI.COMANDO);
        String comando = scanner.next();
        switch (comando.toUpperCase()) {
            case CLI.AYUDA:
                this.help();
                break;
            case CLI.BASICO:
                this.jugarBasic(scanner);
                break;
            case CLI.ENTRENAMIENTO:
                this.jugarTraining(scanner);
                break;
            case CLI.DEMO:
                this.jugarDemo();
                break;
            case CLI.UNDO:
                this.undo();
                break;
            case CLI.REDO:
                this.redo();
                break;
            case CLI.RESET:
                this.reset();
                break;
            case CLI.SALIR:
                this.parar();
                break;
            default:
                throw new UnsupportedOperationException("El comando " + comando + " no existe.");
        }
        return comando;
    }


}
