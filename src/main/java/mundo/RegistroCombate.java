package mundo;

public final class RegistroCombate {
    private final int ronda;
    private final String atacante;
    private final String objetivo;
    private final int danio;

    public RegistroCombate(int ronda, String atacante, String objetivo, int danio) {
        this.ronda = ronda;
        this.atacante = atacante;
        this.objetivo = objetivo;
        this.danio = danio;
    }

    public int getRonda() {
        return ronda;
    }

    public String getAtacante() {
        return atacante;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public int getDanio() {
        return danio;
    }

    @Override
    public String toString() {
        return "Ronda " + ronda + ": " + atacante + " atacó a " + objetivo + " causando " + danio + " de daño";
    }
}
