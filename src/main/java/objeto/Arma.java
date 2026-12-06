package objeto;

import personaje.Personaje;

public class Arma extends Objeto {
    private final int danioBase;

    public Arma(String nombre, int peso, int danioBase) {
        super(nombre, peso);
        if (danioBase < 0) {
            throw new IllegalArgumentException("El daño base no puede ser negativo");
        }
        this.danioBase = danioBase;
    }

    @Override
    public void usar(Personaje personaje) {
        personaje.equiparArma(this);
        System.out.println("   " + personaje.getNombre() + " se equipa " + getNombre() + " su daño base es de " + danioBase);
    }

    public int getDanioBase() {
        return danioBase;
    }
}
