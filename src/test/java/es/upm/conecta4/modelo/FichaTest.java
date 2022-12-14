package es.upm.conecta4.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FichaTest {

    @Test
    void testFicha() {
        Ficha ficha = new Ficha(2, 0, 1, 1);
        assertEquals(2, ficha.getJugador());
        assertEquals(0, ficha.getFila());
        assertEquals(1, ficha.getColumna());
        assertEquals(1, ficha.getJugada());
    }

}
