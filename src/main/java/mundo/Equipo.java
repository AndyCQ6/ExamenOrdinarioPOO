package mundo;

import personaje.Personaje;

import java.util.ArrayList;
import java.util.List;

public class Equipo {
    public static final int MAX_MIEMBROS = 3;

    private final String nombre;
    private final List<Personaje> miembros = new ArrayList<>();

    public Equipo(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del equipo no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public void agregar(Personaje personaje) {
        if (personaje == null) {
            throw new IllegalArgumentException("El personaje no puede ser nulo");
        }
        if (miembros.contains(personaje)) {
            return;
        }
        if (miembros.size() >= MAX_MIEMBROS) {
            throw new IllegalStateException("El equipo " + nombre + " ya tiene " + MAX_MIEMBROS
                    + " miembros; no se puede agregar a " + personaje.getNombre());
        }
        Equipo anterior = personaje.getEquipo();
        if (anterior != null) {
            anterior.quitar(personaje);
        }
        miembros.add(personaje);
        personaje.asignarEquipo(this);
    }

    public void quitar(Personaje personaje) {
        if (miembros.remove(personaje)) {
            personaje.asignarEquipo(null);
        }
    }

    public void disolver() {
        for (Personaje p : miembros) {
            p.asignarEquipo(null);
        }
        miembros.clear();
    }

    public boolean tieneMiembrosVivos() {
        for (Personaje p : miembros) {
            if (p.estaVivo()) {
                return true;
            }
        }
        return false;
    }

    public List<Personaje> getMiembros() {
        return List.copyOf(miembros);
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Equipo " + nombre + " " + miembros;
    }
}
