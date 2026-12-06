package personaje;

public class Dragon extends Enemigo {
    private static final int DANIO_BASE = 15;
    private static final int MULTIPLICADOR_NIVEL = 3;

    public Dragon(String nombre, int nivel, int vidaMaxima) {
        super(nombre, nivel, vidaMaxima);
    }

    @Override
    public int calcularDanio() {
        return DANIO_BASE + MULTIPLICADOR_NIVEL * getNivel();
    }
}
