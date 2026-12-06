package personaje;

public class Guerrero extends Personaje {
    private static final int MULTIPLICADOR_NIVEL = 2;

    private final int fuerza;

    public Guerrero(String nombre, int nivel, int vidaMaxima, int capacidadInventario, int fuerza) {
        super(nombre, nivel, vidaMaxima, capacidadInventario);
        if (fuerza < 0) {
            throw new IllegalArgumentException("La fuerza no puede ser negativa");
        }
        this.fuerza = fuerza;
    }

    @Override
    public int calcularDanio() {
        return fuerza + MULTIPLICADOR_NIVEL * getNivel();
    }

    public int getFuerza() {
        return fuerza;
    }
}
