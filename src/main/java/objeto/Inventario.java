package objeto;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private final int capacidadMaxima;
    private final List<Objeto> objetos = new ArrayList<>();

    public Inventario(int capacidadMaxima) {
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        this.capacidadMaxima = capacidadMaxima;
    }

    public int getPesoActual() {
        int total = 0;
        for (Objeto o : objetos) {
            total += o.getPeso();
        }
        return total;
    }

    public void agregar(Objeto objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException("El objeto no puede ser nulo");
        }
        if (getPesoActual() + objeto.getPeso() > capacidadMaxima) {
            throw new CapacidadExcedidaException("No cabe " + objeto.getNombre() + ": " + objeto.getPeso()
                    + " kg más los " + getPesoActual() + " kg actuales exceden la capacidad de "
                    + capacidadMaxima + " kg");
        }
        objetos.add(objeto);
    }

    /**
     * Sobrecarga de agregar (R6): agrega varios objetos a la vez.
     * Primero revisa que todos quepan, para no dejar el inventario a medias.
     */
    public void agregar(List<Objeto> nuevos) {
        int pesoNuevo = 0;
        for (Objeto o : nuevos) {
            pesoNuevo += o.getPeso();
        }
        if (getPesoActual() + pesoNuevo > capacidadMaxima) {
            throw new CapacidadExcedidaException("Los " + nuevos.size() + " objetos (" + pesoNuevo
                    + " kg) no caben en la capacidad de " + capacidadMaxima + " kg");
        }
        for (Objeto o : nuevos) {
            agregar(o);
        }
    }

    public boolean quitar(Objeto objeto) {
        return objetos.remove(objeto);
    }

    public boolean contiene(Objeto objeto) {
        return objetos.contains(objeto);
    }

    public List<Objeto> vaciar() {
        List<Objeto> sacados = new ArrayList<>(objetos);
        objetos.clear();
        return sacados;
    }

    public List<Objeto> getObjetos() {
        return List.copyOf(objetos);
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public String listar() {
        return objetos + " | peso " + getPesoActual() + "/" + capacidadMaxima + " kg";
    }
}
