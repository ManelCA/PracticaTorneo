package pps.ud1.torneo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class EquipoTest {
    /* Test de los tipos de torneo que puede participar cada persona */
    @Test
    void categoriaJugadorIndividual() {
        Equipo e = new Equipo(1, "LosPacos", 10);
        Assertions.assertEquals(TipoTorneo.EQUIPOS, e.getTipoTorneo());
    }

    /* Test para comprobar que el equipo se crea vacío */
    @Test
    void comprobarCreacionEquipoVacio() {
        Equipo e = new Equipo(1, "LosPacos", 10);
        Assertions.assertEquals(new ArrayList<>(), e.getIntegrantes());
        // Assertions.assertEquals(0, e.getIntegrantes().size());
    }

    /* Test para comprobar que se crea dentro de un equipo */
    @Test
    void comprobarCreacionIntegrantesNulos() {
        Equipo e = new Equipo(1, "LosPacos", 10);
        e.agregarIntegrante(null);
        Assertions.assertEquals(new ArrayList<>(), e.getIntegrantes());
    }

    /* Test para comprobar que se crea dentro de un equipo */
    @Test
    void comprobarCreacionIntegrantesRepetidos() {
        Equipo e = new Equipo(1, "LosPacos", 10);
        JugadorIndividual j = new JugadorIndividual(1, "Juan", 22);
        JugadorIndividual j2 = new JugadorIndividual(1, "Juan", 22);
        e.agregarIntegrante(j);
        e.agregarIntegrante(j2);
        Assertions.assertEquals(new ArrayList<>(), e.getIntegrantes());
    }

    /* Test para comprobar que se crea dentro de un equipo */
    @Test
    void comprobarBorradoVacio() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Equipo e = new Equipo(1, "LosPacos", 10);
            e.eliminarIntegrante(1);
        });
    }

    /* Test para calcular la puntuación total  */
    @Test
    void comprobarPuntuacionTotal() {
        Equipo e = new Equipo(1, "LosPacos", 10);
        JugadorIndividual jugador1 = new JugadorIndividual(1, "Carlos", 20);
        JugadorIndividual jugador2 = new JugadorIndividual(2, "Carlos2", 22);

        e.agregarIntegrante(jugador1);
        e.agregarIntegrante(jugador2);

        jugador1.registrarPuntuacion(10);
        jugador2.registrarPuntuacion(50);

        Assertions.assertEquals(66, e.calcularPuntuacionFinal());
    }
}