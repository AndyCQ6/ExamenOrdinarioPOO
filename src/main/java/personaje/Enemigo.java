package personaje;

public abstract class Enemigo implements Combatiente {
    private static final int VIDA_MINIMA = 0;
    private static final int NIVEL_MINIMO = 1;

    private final String nombre;
    private int vidaActual;
    private final int vidaMaxima;
    private final int nivel;

    protected Enemigo(String nombre, int nivel, int vidaMaxima) {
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
    }

    @Override
    public void recibirDanio(int danio) {
        if (danio < 0) {
            throw new IllegalArgumentException("El daño no puede ser negativo");
        }
        vidaActual = Math.max(VIDA_MINIMA, vidaActual - danio);
    }

    @Override
    public boolean estaVivo() {
        return vidaActual > VIDA_MINIMA;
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

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + nombre + " (vida " + vidaActual + "/" + vidaMaxima
                + ", nivel " + nivel + ")";
    }
}
