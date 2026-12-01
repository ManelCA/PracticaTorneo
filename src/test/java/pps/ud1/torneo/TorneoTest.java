package pps.ud1.torneo;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TorneoTest {
    /* Test para comprobar el nombre vacío */
    @Test
    void comprobarNombreVacioTorneo() {
        assertThrows(IllegalArgumentException.class, () -> {
            Torneo e = new Torneo("", TipoTorneo.EQUIPOS, 10, LocalDate.now(), LocalDate.of(2002,10,2));
        });
    }
}