package personaje;

import mundo.Equipo;
import mundo.Mapa;
import objeto.Arma;
import objeto.Inventario;
import objeto.Objeto;

import java.util.List;

public abstract class Personaje implements Combatiente {
    private static final int VIDA_MINIMA = 0;
    private static final int NIVEL_MINIMO = 1;

    private final String nombre;
    private int vidaActual;
    private final int vidaMaxima;
    private final int nivel;

    private Inventario inventario;

    private Equipo equipo;

    private Arma armaEquipada;

    protected Personaje(String nombre, int nivel, int vidaMaxima, int capacidadInventario) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (nivel < NIVEL_MINIMO) {
            throw new IllegalArgumentException("El nivel debe ser al menos " + NIVEL_MINIMO);
        }
        if (vidaMaxima <= VIDA_MINIMA) {
            throw new IllegalArgumentException("La vida máxima debe ser mayor a " + VIDA_MINIMA);
        }
        this.nombre = nombre;
        this.nivel = nivel;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.inventario = new Inventario(capacidadInventario);
    }

    @Override
    public void recibirDanio(int danio) {
        if (danio < 0) {
            throw new IllegalArgumentException("El daño no puede ser negativo");
        }
        if (!estaVivo()) {
            return;
        }
        vidaActual = Math.max(VIDA_MINIMA, vidaActual - danio);
        if (!estaVivo()) {
            eliminar();
        }
    }

    private void eliminar() {
        List<Objeto> objetos = inventario.vaciar();
        Mapa.soltar(objetos);
        inventario = null;
        armaEquipada = null;
        System.out.println("   >> " + nombre + " ha sido ELIMINADO!. Sus " + objetos.size()
                + " objetos han caído al suelo y su inventario dejó de existir.");
    }

    public void curar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad a curar debe ser positiva");
        }
        if (!estaVivo()) {
            throw new IllegalStateException(nombre + " fue eliminado y no puede curarse");
        }
        vidaActual = Math.min(vidaMaxima, vidaActual + cantidad);
    }

    public void usarObjeto(Objeto objeto) {
        if (!estaVivo()) {
            throw new IllegalStateException(nombre + " fue eliminado y no puede usar objetos");
        }
        if (!inventario.contiene(objeto)) {
            throw new IllegalArgumentException(nombre + " no tiene " + objeto.getNombre() + " en su inventario");
        }
        objeto.usar(this);
    }

    public void equiparArma(Arma arma) {
        this.armaEquipada = arma;
    }

    public void asignarEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    @Override
    public boolean estaVivo() {
        return vidaActual > VIDA_MINIMA;
    }

    public boolean tieneInventario() {
        return inventario != null;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    public int getVidaActual() {
        return vidaActual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public int getNivel() {
        return nivel;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public Arma getArmaEquipada() {
        return armaEquipada;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + nombre + " (vida " + vidaActual + "/" + vidaMaxima
                + ", nivel " + nivel + ")";
    }
}
