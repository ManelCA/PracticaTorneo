package pps.ud1.torneo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class JugadorIndividualTest {
    /*Test del ID negativo*/
    @Test
    void testIdNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            new JugadorIndividual(-1, "Juan", 22);
        });
    }

    /* Test de los tipos de torneo que puede participar cada persona */
    @Test
    void categoriaJugadorIndividual() {
        JugadorIndividual j = new JugadorIndividual(1, "Paco", 18);
        Assertions.assertEquals(TipoTorneo.INDIVIDUAL, j.getTipoTorneo());
    }

    /* Test para comprobar el nombre vacío */
    @Test
    void comprobarNombreVacio() {
        assertThrows(IllegalArgumentException.class, () -> {
            JugadorIndividual e = new JugadorIndividual(1, "", 20);
        });
    }

    /* Test para comprobar la edad del participante */
    @Test
    void comprobarEdadParticipante() {
        assertThrows(IllegalArgumentException.class, () -> {
            JugadorIndividual e = new JugadorIndividual(1, "Paco", 10);
        });
    }

    /* Test para comprobar que la puntuación del participante empiece con 0 */
    @Test
    void comprobarPuntuacionParticipante() {
        JugadorIndividual e = new JugadorIndividual(1, "Paco", 17);
        Assertions.assertTrue(e.getPuntuaciones().isEmpty());
    }

    /* Test para comprobar que la puntuación del participante empiece con 0 */
    @Test
    void comprobarPuntuacionParticipanteNegativa() {
        assertThrows(IllegalArgumentException.class, () -> {
            JugadorIndividual e = new JugadorIndividual(1, "Paco", 17);
            e.registrarPuntuacion(-10);
        });
    }

    /* Test para comprobar la puntuación del jugador  */
    @Test
    void comprobarPuntuacionJugador() {
        JugadorIndividual j1 = new JugadorIndividual(1, "Juanito", 20);

        assertThrows(IllegalArgumentException.class, () -> {
            j1.registrarPuntuacion(-10);
        });

        j1.registrarPuntuacion(20);
        j1.registrarPuntuacion(20);

        assertEquals(40, j1.calcularPuntuacionFinal());
    }
}