package pps.ud1.torneo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TorneoTest {
    /* Test para comprobar el nombre vacío */
    @Test
    void comprobarNombreVacioTorneo() {
        assertThrows(IllegalArgumentException.class, () -> {
            Torneo e = new Torneo("", TipoTorneo.EQUIPOS, 10, LocalDate.now(), LocalDate.of(2002, 10, 2));
        });
    }

    /* Test para comprobar nombre de torneo y participantes */
    @Test
    void comprobarTorneo() {
        Assertions.assertAll("Varias pruebas",
                // Nombre vacío
                () -> Assertions.assertThrows(IllegalArgumentException.class, () ->
                        new Torneo("", TipoTorneo.EQUIPOS, 10, LocalDate.now(), LocalDate.of(2030, 10, 2))),

                // Nombre Null
                () -> Assertions.assertThrows(IllegalArgumentException.class, () ->
                        new Torneo(null, TipoTorneo.EQUIPOS, 10, LocalDate.now(), LocalDate.of(2030, 10, 2))),

                // Capacidad Máxima 0
                () -> Assertions.assertThrows(IllegalArgumentException.class, () ->
                        new Torneo("Hola", TipoTorneo.EQUIPOS, 0, LocalDate.now(), LocalDate.of(2030, 10, 2)))
        );
    }

    /* Test para comprobar que la fecha de inicio es superior a la de fin */
    @Test
    void comprobarFecha() {
        assertThrows(IllegalArgumentException.class, () -> {
            Torneo e = new Torneo("Juan", TipoTorneo.EQUIPOS, 10, LocalDate.now(), LocalDate.of(2002, 10, 2));
        });
    }

    /* Test para comprobar que el torneo debe ser Individual o de equipos */
    @Test
    void comprobarTipoTorneo() {
        Torneo e1 = new Torneo("Juan", TipoTorneo.EQUIPOS, 10, LocalDate.now(), LocalDate.of(2030, 10, 2));

        Assertions.assertEquals(TipoTorneo.EQUIPOS, e1.getTipo());

        Torneo e2 = new Torneo("Juan", TipoTorneo.INDIVIDUAL, 10, LocalDate.now(), LocalDate.of(2030, 10, 2));

        Assertions.assertEquals(TipoTorneo.INDIVIDUAL, e2.getTipo());
    }

    /* Test para comprobar el estado del Torneo */
    @Test
    void comprobarEstadoTorneo() {
        Torneo e1 = new Torneo("Juan", TipoTorneo.EQUIPOS, 10, LocalDate.now(), LocalDate.of(2030, 10, 2));
        Assertions.assertEquals(EstadoTorneo.CREADO, e1.getEstado());
        e1.cambiarEstado(EstadoTorneo.EN_CURSO);
        Assertions.assertEquals(EstadoTorneo.EN_CURSO, e1.getEstado());
        e1.cambiarEstado(EstadoTorneo.FINALIZADO);
        Assertions.assertEquals(EstadoTorneo.FINALIZADO, e1.getEstado());

        Torneo e2 = new Torneo("Juan", TipoTorneo.EQUIPOS, 10, LocalDate.now(), LocalDate.of(2030, 10, 2));
        Assertions.assertEquals(EstadoTorneo.CREADO, e2.getEstado());
        e2.cambiarEstado(EstadoTorneo.EN_CURSO);
        Assertions.assertEquals(EstadoTorneo.EN_CURSO, e2.getEstado());
        e2.cambiarEstado(EstadoTorneo.CANCELADO);
        Assertions.assertEquals(EstadoTorneo.CANCELADO, e2.getEstado());

        Torneo e3 = new Torneo("Juan", TipoTorneo.EQUIPOS, 10, LocalDate.now(), LocalDate.of(2030, 10, 2));
        Assertions.assertEquals(EstadoTorneo.CREADO, e3.getEstado());
        e3.cambiarEstado(EstadoTorneo.CANCELADO);
        Assertions.assertEquals(EstadoTorneo.CANCELADO, e3.getEstado());
    }

    /* Test para comprobar participantes repetidos */
    @Test
    void comprobarParticipantesRepetidos() {
        Torneo e1 = new Torneo("Juan", TipoTorneo.INDIVIDUAL, 10, LocalDate.now(), LocalDate.of(2030, 10, 2));
        assertThrows(IllegalArgumentException.class, () -> {
            JugadorIndividual j1 = new JugadorIndividual(1, "Juan", 20);
            JugadorIndividual j2 = new JugadorIndividual(1, "Juan", 20);

            e1.inscribir(j1);
            e1.inscribir(j2);
        });
    }

    /* Test para comprobar que un jugador individual  */
    @Test
    void comprobarJugadorIndividualDistintosEquipos() {
        assertThrows(IllegalArgumentException.class, () -> {
            Torneo t1 = new Torneo("Juan", TipoTorneo.INDIVIDUAL, 10, LocalDate.now(), LocalDate.of(2030, 10, 2));

            Equipo e1 = new Equipo(1, "Manolitos", 10);
            Equipo e2 = new Equipo(2, "Manolitos2", 10);

            JugadorIndividual j2 = new JugadorIndividual(2, "Juan", 20);
            JugadorIndividual j1 = new JugadorIndividual(1, "Paco", 20);
            JugadorIndividual j3 = new JugadorIndividual(4, "Paquito", 20);
            JugadorIndividual j4 = new JugadorIndividual(3, "Fran", 20);

            e1.agregarIntegrante(j1);
            e1.agregarIntegrante(j2);
            e1.agregarIntegrante(j3);

            e2.agregarIntegrante(j4);
            e2.agregarIntegrante(j2);

            t1.inscribir(e1);
            t1.inscribir(e2);
        });
    }
}