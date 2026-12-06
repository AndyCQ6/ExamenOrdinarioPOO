package personaje;

public class Arquero extends Personaje {
    private static final int FLECHAS_POR_ATAQUE = 1;

    private final int punteria;
    private int flechas;

    public Arquero(String nombre, int nivel, int vidaMaxima, int capacidadInventario, int punteria, int flechas) {
        super(nombre, nivel, vidaMaxima, capacidadInventario);
        if (punteria <= 0 || flechas < 0) {
            throw new IllegalArgumentException("Puntería debe ser positiva y las flechas no negativas");
        }
        this.punteria = punteria;
        this.flechas = flechas;
    }

    @Override
    public int calcularDanio() {
        if (flechas < FLECHAS_POR_ATAQUE) {
            return 0;
        }
        flechas -= FLECHAS_POR_ATAQUE;
        return punteria + getNivel();
    }

    public int getFlechas() {
        return flechas;
    }

    public int getPunteria() {
        return punteria;
    }
}
