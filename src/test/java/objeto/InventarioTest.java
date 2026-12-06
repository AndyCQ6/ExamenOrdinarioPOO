package objeto;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InventarioTest {
    @Test
    void rechazaUnObjetoQueExcedeLaCapacidad() {
        Inventario inventario = new Inventario(10);
        inventario.agregar(new Arma("Espada", 8, 5));

        assertThrows(CapacidadExcedidaException.class,
                () -> inventario.agregar(new Pocion("Poción", 3, 10)));
        assertEquals(8, inventario.getPesoActual());
    }

    @Test
    void agregarUnaListaEsTodoONada() {
        Inventario inventario = new Inventario(10);
        List<Objeto> objetos = List.of(new Arma("Espada", 6, 5), new Arma("Hacha", 6, 7));

        assertThrows(CapacidadExcedidaException.class, () -> inventario.agregar(objetos));
        assertEquals(0, inventario.getPesoActual());
    }
}
