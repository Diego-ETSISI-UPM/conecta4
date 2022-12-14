package es.upm.conecta4.consola;

public class ManejadorError {
    private final CLI cli;
    private final Vista vista;

    public ManejadorError(CLI cli, Vista vista) {
        this.cli = cli;
        this.vista = vista;
    }

    public void manejadorErrores() {
        try {
            this.cli.procesarComando();
        } catch (Exception e) {
            this.vista.muestraMensaje("ERROR (" + e.getClass().getSimpleName() + ")" + e.getMessage());
            this.manejadorErrores();
        }
    }


}
