package objeto;

import personaje.Personaje;

public class Pocion extends Objeto {
    private final int vidaRestaurada;

    public Pocion(String nombre, int peso, int vidaRestaurada) {
        super(nombre, peso);
        if (vidaRestaurada <= 0) {
            throw new IllegalArgumentException("La vida restaurada debe ser positiva");
        }
        this.vidaRestaurada = vidaRestaurada;
    }

    @Override
    public void usar(Personaje personaje) {
        int antes = personaje.getVidaActual();
        personaje.curar(vidaRestaurada);
        personaje.getInventario().quitar(this);
        System.out.println("   " + personaje.getNombre() + " bebe " + getNombre() + ": vida "
                + antes + " -> " + personaje.getVidaActual());
    }

    public int getVidaRestaurada() {
        return vidaRestaurada;
    }
}
