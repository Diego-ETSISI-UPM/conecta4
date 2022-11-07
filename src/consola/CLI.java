package consola;

import servicios.ServicioPartida;

import java.util.Scanner;

public class CLI {
    private final ServicioPartida partida;
    private final Vista vista;
    public static final String DELIMITER_ANY_WHITE_SPACE = "\\s";
    public final static String MENU = "Conecta4_MENU(Jugar,Salir)";
    public final static String PLAY = "JUGAR";
    public final static String SALIR = "SALIR";

    public CLI(ServicioPartida partida, Vista vista) {
        this.partida = partida;
        this.vista = vista;
    }

    private int pedirColumna() {
        Scanner teclado = new Scanner(System.in);
        this.vista.mensajeIntroduce();
        return teclado.nextInt();
    }

    public void jugar() {
        boolean terminado = false;
        while (!terminado) {
            vista.mostrar(this.partida.getTablero());
            terminado = this.partida.hacerJugadaNueva(pedirColumna());
            this.vista.mensajeJugada(this.partida.getTablero().getJugadasHechas(),
                    this.partida.getTablero().lastFichaJugador(), this.partida.getTablero().lastFichaColumna(),
                    this.partida.getTablero().lastFichaFila());
        }
        this.vista.mostrar(this.partida.getTablero());
        if (this.partida.comprobartableroCompleto()) {
            this.vista.mensajeNoHayGanador();
        } else {
            this.vista.mensajeHayGanador(this.partida.getTablero().lastFichaJugador());
        }
        this.partida.reiniciar();
    }

    public void procesarComando() {
        Scanner entrada = new Scanner(System.in).useDelimiter(CLI.DELIMITER_ANY_WHITE_SPACE);
        String comando;
        do {
            comando = leerComando(entrada);
        } while (entrada != null && !CLI.SALIR.equalsIgnoreCase(comando.toUpperCase()));
    }

    private void salir() {
        this.vista.muestraMensaje("Hasta pronto");
    }

    public String leerComando(Scanner scanner) {
        this.vista.muestraMensaje(CLI.MENU);
        String comando = scanner.next();
        switch (comando.toUpperCase()) {
            case CLI.PLAY:
                this.jugar();
                break;
            case CLI.SALIR:
                this.salir();
                break;
            default:
                throw new UnsupportedOperationException("El comando " + comando + " no existe.");
        }
        return comando;
    }
}
