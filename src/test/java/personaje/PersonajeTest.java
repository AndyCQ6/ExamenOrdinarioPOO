package personaje;

import mundo.Mapa;
import objeto.Arma;
import objeto.Pocion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PersonajeTest {
    @BeforeEach
    void limpiarMapa() {
        Mapa.limpiar();
    }

    @Test
    void cadaSubtipoCalculaSuAtaqueSegunSuFormula() {
        Guerrero guerrero = new Guerrero("G", 3, 100, 10, 15);
        Mago mago = new Mago("M", 4, 100, 10, 12, 20);
        Arquero arquero = new Arquero("A", 3, 100, 10, 14, 5);

        assertEquals(21, guerrero.calcularDanio());
        assertEquals(28, mago.calcularDanio());
        assertEquals(17, arquero.calcularDanio());
        assertEquals(10, mago.getMana());
        assertEquals(4, arquero.getFlechas());
    }

    @Test
    void magoSinManaYArqueroSinFlechasAtacanCero() {
        Mago mago = new Mago("M", 4, 100, 10, 12, 5);
        Arquero arquero = new Arquero("A", 3, 100, 10, 14, 0);

        assertEquals(0, mago.calcularDanio());
        assertEquals(0, arquero.calcularDanio());
    }

    @Test
    void dragonCausaMasDanioQueOrcoAlMismoNivel() {
        assertTrue(new Dragon("D", 3, 100).calcularDanio() > new Orco("O", 3, 100).calcularDanio());
    }

    @Test
    void recibirDanioNoDejaLaVidaPorDebajoDeCero() {
        Guerrero guerrero = new Guerrero("G", 1, 50, 10, 5);
        guerrero.recibirDanio(500);

        assertEquals(0, guerrero.getVidaActual());
        assertFalse(guerrero.estaVivo());
    }

    @Test
    void pocionNoExcedeLaVidaMaximaYSeConsume() {
        Guerrero guerrero = new Guerrero("G", 1, 100, 10, 5);
        Pocion pocion = new Pocion("Poción", 1, 50);
        guerrero.getInventario().agregar(pocion);
        guerrero.recibirDanio(20);

        guerrero.usarObjeto(pocion);

        assertEquals(100, guerrero.getVidaActual());
        assertFalse(guerrero.getInventario().contiene(pocion));
    }

    @Test
    void alSerEliminadoSusObjetosCaenAlSueloYSuInventarioDejaDeExistir() {
        Guerrero guerrero = new Guerrero("G", 1, 30, 10, 5);
        Arma espada = new Arma("Espada", 3, 7);
        guerrero.getInventario().agregar(espada);

        guerrero.recibirDanio(30);

        assertNull(guerrero.getInventario());
        assertTrue(Mapa.getObjetosEnSuelo().contains(espada));
    }
}
