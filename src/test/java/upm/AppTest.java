package upm;

import es.upm.conecta4.modelo.Ficha;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    private final Ficha ficha = new Ficha(2, 0, 1, 1);

    @Test
    void testFicha() {
        assertEquals(2, ficha.getJugador());
        assertEquals(0, ficha.getFila());
        assertEquals(1, ficha.getColumna());
        assertEquals(1, ficha.getJugada());
    }
}
