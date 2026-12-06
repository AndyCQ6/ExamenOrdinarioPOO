package personaje;

public class Orco extends Enemigo {
    private static final int DANIO_BASE = 5;
    private static final int MULTIPLICADOR_NIVEL = 2;

    public Orco(String nombre, int nivel, int vidaMaxima) {
        super(nombre, nivel, vidaMaxima);
    }

    @Override
    public int calcularDanio() {
        return DANIO_BASE + MULTIPLICADOR_NIVEL * getNivel();
    }
}
