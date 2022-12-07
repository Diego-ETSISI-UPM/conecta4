package es.upm.conecta4.consola;

import es.upm.conecta4.servicios.ServicioPartida;

import java.util.Scanner;

public class CLI {
    private final ServicioPartida partida;
    private final Vista vista;
    public static final String DELIMITER_ANY_WHITE_SPACE = "\\s";
    public final static String COMANDO = "COMANDO";
    public final static String AYUDA = "?";
    public final static String BASICO = "B";
    public final static String ENTRENAMIENTO = "E";
    public final static String DEMO = "D";
    public final static String UNDO = "U";
    public final static String REDO = "RE";
    public final static String RESET = "R";
    public final static String SALIR = "S";

    public CLI(ServicioPartida partida, Vista vista) {
        this.partida = partida;
        this.vista = vista;
    }

    public void help() {
        this.vista.muestraMensaje(CLI.AYUDA + "\t\t\t:Muestra la ayuda");
        this.vista.muestraMensaje(CLI.BASICO + " <columna>\t:Jugada en modo 1vs1");
        this.vista.muestraMensaje(CLI.ENTRENAMIENTO + " <columna>\t:Jugada en modo entrenamiento");
        this.vista.muestraMensaje(CLI.DEMO + "\t\t\t:Demo del juego");
        this.vista.muestraMensaje(CLI.UNDO + "\t\t\t:Vuelve al estado anterior");
        this.vista.muestraMensaje(CLI.REDO + "\t\t\t:Vuelve al estado posterior");
        this.vista.muestraMensaje(CLI.RESET + "\t\t\t:Resetea el tablero");
        this.vista.muestraMensaje(CLI.SALIR + "\t\t\t:Salir del juego");
        Scanner scanner = new Scanner(System.in);
        this.leerComando(scanner);
    }

    public void jugarBasic(Scanner scanner) {
        int columna = scanner.nextInt();
        this.partida.hacerJugadaNueva(columna-1);
        this.leerComando(scanner);
    }

    public void jugarTraining(Scanner scanner) {
        int columna = scanner.nextInt();
        this.partida.hacerJugadaNuevaEntrenamiento(columna-1);
        this.leerComando(scanner);
    }

    public void jugarDemo() {
        this.partida.modoDemo();
    }

    private void undo() {
        this.partida.undo();
    }

    private void redo() {
        this.partida.redo();
    }

    public void reset() {
        this.partida.reiniciar();
        /*
        Scanner scanner = new Scanner(System.in);
        this.leerComando(scanner);
        */
    }

    private void parar() {
        this.vista.muestraMensaje("Hasta pronto");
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
        this.vista.muestraComando(CLI.COMANDO);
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
                break;
            default:
                throw new UnsupportedOperationException("El comando " + comando + " no existe.");
        }
        return comando;
    }


}
