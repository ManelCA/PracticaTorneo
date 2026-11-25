package pps.ud1.torneo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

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


    }
}