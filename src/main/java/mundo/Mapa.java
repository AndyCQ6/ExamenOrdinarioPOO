package mundo;

import objeto.Objeto;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class Mapa {
    private static final List<Objeto> objetosEnSuelo = new ArrayList<>();

    private Mapa() {
    }

    public static void soltar(Collection<Objeto> objetos) {
        objetosEnSuelo.addAll(objetos);
    }

    public static List<Objeto> getObjetosEnSuelo() {
        return List.copyOf(objetosEnSuelo);
    }

    public static void limpiar() {
        objetosEnSuelo.clear();
    }
}
