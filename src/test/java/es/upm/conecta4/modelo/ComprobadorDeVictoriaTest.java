package es.upm.conecta4.modelo;

import es.upm.conecta4.consola.Vista;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ComprobadorDeVictoriaTest {

    private final Tablero tablero = new Tablero();
    private final Vista vista = new Vista(); //tablero
    private final ComprobadorDeVictoria comprobadorDeVictoria = new ComprobadorDeVictoria();

    @Test
    void testComprobadorDeVictoriaWithVertical() {
        Ficha[][] matriz = new Ficha[6][7];
        for (int fila = 0; fila < 4; fila++) {
            Ficha ficha = new Ficha(2, fila, 0, 0);
            matriz[fila][0] = ficha;
        }
        vista.mostrarEstado(matriz);
        assertTrue(this.comprobadorDeVictoria.comprobarHayGanador(matriz, 2, 3, 0, 6, 7));
    }

    @Test
    void testComprobadorDeVictoriaWithHorizontal() {
        Ficha[][] matriz = new Ficha[6][7];
        for (int columna = 0; columna < 4; columna++) {
            Ficha ficha = new Ficha(2, 0, columna, 0);
            matriz[0][columna] = ficha;
        }
        vista.mostrarEstado(matriz);
        assertTrue(this.comprobadorDeVictoria.comprobarHayGanador(matriz, 2, 0, 3, 6, 7));
    }

    @Test
    void testComprobadorDeVictoriaWithDiagonalAscendente() {
        Ficha[][] matriz = new Ficha[6][7];
        int fila = 0;
        for (int columna = 1; columna < 5; columna++) {
            Ficha ficha = new Ficha(2, fila, columna, 0);
            matriz[fila][columna] = ficha;
            fila++;
        }
        vista.mostrarEstado(matriz);
        assertTrue(this.comprobadorDeVictoria.comprobarHayGanador(matriz, 2, 3, 4, 6, 7));
    }

    @Test
    void testComprobadorDeVictoriaWithDiagonalDescendente() {
        Ficha[][] matriz = new Ficha[6][7];
        int fila = 3;
        for (int columna = 1; columna < 5; columna++) {
            Ficha ficha = new Ficha(2, fila, columna, 0);
            matriz[fila][columna] = ficha;
            fila--;
        }
        vista.mostrarEstado(matriz);
        assertTrue(this.comprobadorDeVictoria.comprobarHayGanador(matriz, 2, 0, 4, 6, 7));
    }
}
