package mundo;

import personaje.Combatiente;
import personaje.Enemigo;
import personaje.Personaje;

import java.util.ArrayList;
import java.util.List;

public class Mazmorra {
    private final String nombre;
    private final Equipo equipo;
    private final List<Enemigo> enemigos;
    private final List<RegistroCombate> historial = new ArrayList<>();
    private int ronda = 0;
    private boolean terminada = false;

    public Mazmorra(String nombre, Equipo equipo, List<Enemigo> enemigos) {
        if (equipo == null || equipo.getMiembros().isEmpty()) {
            throw new IllegalArgumentException("La mazmorra necesita un equipo con miembros");
        }
        if (enemigos == null || enemigos.isEmpty()) {
            throw new IllegalArgumentException("La mazmorra necesita al menos un enemigo");
        }
        this.nombre = nombre;
        this.equipo = equipo;
        this.enemigos = new ArrayList<>(enemigos);
    }

    public boolean ejecutarRonda() {
        if (terminada) {
            return false;
        }
        ronda++;
        System.out.println("--- Ronda " + ronda + " ---");

        for (Personaje p : equipo.getMiembros()) {
            Enemigo objetivo = primerEnemigoVivo();
            if (p.estaVivo() && objetivo != null) {
                atacar(p, objetivo);
            }
        }
        for (Enemigo e : enemigos) {
            Personaje objetivo = primerPersonajeVivo();
            if (e.estaVivo() && objetivo != null) {
                atacar(e, objetivo);
            }
        }

        if (!equipo.tieneMiembrosVivos() || primerEnemigoVivo() == null) {
            terminar();
        }
        return !terminada;
    }

    public void simular() {
        while (ejecutarRonda()) {
        }
    }

    private void atacar(Combatiente atacante, Combatiente objetivo) {
        int danio = atacante.calcularDanio();
        RegistroCombate registro = new RegistroCombate(ronda, atacante.getNombre(), objetivo.getNombre(), danio);
        historial.add(registro);
        System.out.println("   " + registro);
        objetivo.recibirDanio(danio);
    }

    private void terminar() {
        terminada = true;
        boolean ganoEquipo = equipo.tieneMiembrosVivos();
        System.out.println("=== La mazmorra " + nombre + " terminó en la ronda " + ronda + ". "
                + (ganoEquipo ? "¡Ganó el equipo!" : "Los enemigos vencieron.") + " ===");
        equipo.disolver();
    }

    private Enemigo primerEnemigoVivo() {
        for (Enemigo e : enemigos) {
            if (e.estaVivo()) {
                return e;
            }
        }
        return null;
    }

    private Personaje primerPersonajeVivo() {
        for (Personaje p : equipo.getMiembros()) {
            if (p.estaVivo()) {
                return p;
            }
        }
        return null;
    }

    public boolean estaTerminada() {
        return terminada;
    }

    public int getRonda() {
        return ronda;
    }

    public List<RegistroCombate> getHistorial() {
        return List.copyOf(historial);
    }
}
