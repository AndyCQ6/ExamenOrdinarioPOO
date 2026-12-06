package personaje;

public interface Combatiente {
    int calcularDanio();

    void recibirDanio(int danio);

    boolean estaVivo();

    String getNombre();
}
