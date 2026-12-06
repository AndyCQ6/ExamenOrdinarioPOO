package personaje;

public class Mago extends Personaje {
    private static final int COSTO_HECHIZO = 10;
    private static final int MULTIPLICADOR_PODER = 2;

    private final int poderMagico;
    private int mana;

    public Mago(String nombre, int nivel, int vidaMaxima, int capacidadInventario, int poderMagico, int mana) {
        super(nombre, nivel, vidaMaxima, capacidadInventario);
        if (poderMagico <= 0 || mana < 0) {
            throw new IllegalArgumentException("Poder mágico debe ser positivo y el maná no negativo");
        }
        this.poderMagico = poderMagico;
        this.mana = mana;
    }

    @Override
    public int calcularDanio() {
        if (mana < COSTO_HECHIZO) {
            return 0;
        }
        mana -= COSTO_HECHIZO;
        return MULTIPLICADOR_PODER * poderMagico + getNivel();
    }

    public int getMana() {
        return mana;
    }

    public int getPoderMagico() {
        return poderMagico;
    }
}
