package model;

import java.util.ArrayList;
import java.util.List;

public class Personaje {
    private String tipo;
    private Estadisticas estadisticas;
    private List<Habilidad> habilidades;

    //constructor privado del builder
    private Personaje() {
        this.habilidades = new ArrayList<>();
    }

    public void mostrarFicha() {
        System.out.println("=============================");
        System.out.println("  PERSONAJE: " + tipo.toUpperCase());
        System.out.println("=============================");
        System.out.println("ESTADISTICAS:");
        System.out.println(estadisticas);
        System.out.println("HABILIDADES:");
        if (habilidades.isEmpty()) {
            System.out.println("  (ninguna)");
        } else {
            for (Habilidad h : habilidades) {
                System.out.println("  - " + h.getNombre());
            }
        }
        System.out.println("=============================");
    }

    public void usarTodasLasHabilidades() {
        System.out.println("\n>> Ejecutando habilidades de " + tipo + ":");
        for (Habilidad h : habilidades) {
            h.usar();
        }
    }

    // clase interna para el Builder base
    public static abstract class PersonajeBuilder {
        protected Personaje personaje;

        public PersonajeBuilder() {
            this.personaje = new Personaje();
            configurarBase(); // subclase fija con sus stats
        }
        //subclase con tipo y estadísticas base
        protected abstract void configurarBase();

        //encadenar habilidades
        public PersonajeBuilder agregarHabilidad(Habilidad habilidad) {
            personaje.habilidades.add(habilidad);
            return this;
        }
        //patron builder
        public Personaje build() {
            return personaje;
        }
    }

    //builder concreto para el guerrero
    public static class GuerreroBuilder extends PersonajeBuilder {
        @Override
        protected void configurarBase() {
            personaje.tipo = "Guerrero";
            personaje.estadisticas = new Estadisticas(10, 2, 8, 8,4,2);
        }
    }

    // builder concreto para el mago
    public static class MagoBuilder extends PersonajeBuilder {
        @Override
        protected void configurarBase() {
            personaje.tipo = "Mago";
            personaje.estadisticas = new Estadisticas(3, 10, 6, 6,8,6);
        }
    }
    // builder concreto para vecna
    public static class VecnaBuilder extends PersonajeBuilder {
        @Override
        protected void configurarBase() {
            personaje.tipo = "Vecna";
            personaje.estadisticas = new Estadisticas(100, 100, 100, 100,100,100);
        }
    }
}
