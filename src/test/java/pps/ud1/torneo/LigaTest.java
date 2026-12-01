package pps.ud1.torneo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LigaTest {
    /* Test para comprobar el nombre vacío */
    @Test
    void comprobarNombreVacioLiga() {
        assertThrows(IllegalArgumentException.class, () -> {
            Liga e = new Liga("", 10);
        });
    }
}