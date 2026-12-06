package mundo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import personaje.Enemigo;
import personaje.Guerrero;
import personaje.Orco;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EquipoYMazmorraTest {
    @BeforeEach
    void limpiarMapa() {
        Mapa.limpiar();
    }

    private Guerrero guerrero(String nombre) {
        return new Guerrero(nombre, 1, 100, 10, 10);
    }

    @Test
    void equipoRechazaAlCuartoMiembro() {
        Equipo equipo = new Equipo("E");
        equipo.agregar(guerrero("A"));
        equipo.agregar(guerrero("B"));
        equipo.agregar(guerrero("C"));

        assertThrows(IllegalStateException.class, () -> equipo.agregar(guerrero("D")));
    }

    @Test
    void alCambiarDeEquipoDejaElAnterior() {
        Equipo rojo = new Equipo("Rojo");
        Equipo azul = new Equipo("Azul");
        Guerrero g = guerrero("G");
        rojo.agregar(g);

        azul.agregar(g);

        assertTrue(rojo.getMiembros().isEmpty());
        assertSame(azul, g.getEquipo());
    }

    @Test
    void disolverConservaALosPersonajesSinEquipo() {
        Equipo equipo = new Equipo("E");
        Guerrero g = guerrero("G");
        equipo.agregar(g);

        equipo.disolver();

        assertTrue(g.estaVivo());
        assertNull(g.getEquipo());
    }

    @Test
    void mazmorraRegistraAtacanteObjetivoYDanio() {
        Equipo equipo = new Equipo("E");
        Guerrero g = guerrero("G");
        equipo.agregar(g);
        List<Enemigo> enemigos = List.of(new Orco("O", 1, 500));
        Mazmorra mazmorra = new Mazmorra("M", equipo, enemigos);

        mazmorra.ejecutarRonda();

        RegistroCombate primero = mazmorra.getHistorial().get(0);
        assertEquals("G", primero.getAtacante());
        assertEquals("O", primero.getObjetivo());
        assertEquals(12, primero.getDanio());
    }

    @Test
    void elHistorialEsDeSoloLectura() {
        Equipo equipo = new Equipo("E");
        equipo.agregar(guerrero("G"));
        Mazmorra mazmorra = new Mazmorra("M", equipo, List.of(new Orco("O", 1, 10)));
        mazmorra.simular();

        assertThrows(UnsupportedOperationException.class,
                () -> mazmorra.getHistorial().add(new RegistroCombate(9, "X", "Y", 1)));
    }
}
