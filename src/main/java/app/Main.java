package app;

import mundo.Equipo;
import mundo.Mapa;
import mundo.Mazmorra;
import mundo.RegistroCombate;
import objeto.Arma;
import objeto.CapacidadExcedidaException;
import objeto.Pocion;
import personaje.Arquero;
import personaje.Dragon;
import personaje.Enemigo;
import personaje.Guerrero;
import personaje.Mago;
import personaje.Orco;
import personaje.Personaje;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        titulo("1. Creación de personajes e inventarios");
        Mago elena = new Mago("Elena", 4, 60, 10, 12, 30);
        Guerrero rodrigo = new Guerrero("Rodrigo", 3, 120, 20, 15);
        Arquero iker = new Arquero("Iker", 3, 80, 15, 14, 6);

        Arma hacha = new Arma("Hacha de guerra", 8, 12);
        Pocion pocionMayor = new Pocion("Poción mayor", 2, 40);
        Pocion pocionMenor = new Pocion("Poción menor", 1, 15);
        Arma baculo = new Arma("Báculo de roble", 4, 6);

        rodrigo.getInventario().agregar(hacha);
        elena.getInventario().agregar(List.of(pocionMayor, baculo));
        iker.getInventario().agregar(pocionMenor);
        rodrigo.usarObjeto(hacha);

        for (Personaje p : List.of(elena, rodrigo, iker)) {
            System.out.println(p + " -> inventario: " + p.getInventario().listar());
        }

        System.out.println("\nIntento de exceder la capacidad del inventario de Elena:");
        try {
            elena.getInventario().agregar(new Arma("Armadura de mithril", 9, 0));
        } catch (CapacidadExcedidaException e) {
            System.out.println("   Excepción capturada: " + e.getMessage());
        }

        titulo("2. Formación del equipo y mazmorra");
        Equipo valientes = new Equipo("Los Valientes");
        valientes.agregar(elena);
        valientes.agregar(rodrigo);
        valientes.agregar(iker);
        System.out.println(valientes);

        System.out.println("\nIntento de agregar un cuarto personaje:");
        try {
            valientes.agregar(new Guerrero("Bruno", 2, 100, 10, 10));
        } catch (IllegalStateException e) {
            System.out.println("   Excepción capturada: " + e.getMessage());
        }

        List<Enemigo> enemigos = List.of(new Orco("Grumak", 3, 70), new Dragon("Ignis", 5, 160));
        Mazmorra cueva = new Mazmorra("Cueva de Ébano", valientes, enemigos);
        System.out.println("Enemigos: " + enemigos);

        titulo("3. Simulación por rondas");
        boolean pocionUsada = false;
        while (cueva.ejecutarRonda()) {
            if (!pocionUsada && elena.estaVivo() && elena.getVidaActual() < elena.getVidaMaxima()) {
                System.out.println("   (Entre rondas) Elena está herida y usa una poción:");
                elena.usarObjeto(pocionMayor);
                pocionUsada = true;
            }
        }

        titulo("4. Resultados");
        for (Personaje p : List.of(elena, rodrigo, iker)) {
            String inventario = p.tieneInventario() ? p.getInventario().listar() : "YA NO EXISTE";
            System.out.println(p + " | vivo: " + p.estaVivo() + " | inventario: " + inventario);
        }
        System.out.println("Objetos en el suelo del mapa: " + Mapa.getObjetosEnSuelo());

        System.out.println("\nEl equipo se disolvió: " + valientes.getMiembros().isEmpty()
                + " (miembros: " + valientes.getMiembros() + ")");
        Equipo nuevo = new Equipo("Los Sobrevivientes");
        for (Personaje p : List.of(elena, rodrigo, iker)) {
            if (p.estaVivo()) {
                nuevo.agregar(p);
            }
        }
        System.out.println("Los sobrevivientes siguen existiendo y forman un equipo nuevo: " + nuevo);

        titulo("5. Historial completo de combates");
        for (RegistroCombate r : cueva.getHistorial()) {
            System.out.println("   " + r);
        }
    }

    private static void titulo(String texto) {
        System.out.println("\n========== " + texto + " ==========");
    }
}
