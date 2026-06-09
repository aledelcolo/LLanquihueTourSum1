package app;

import model.Direccion;
import model.Persona;
import model.Guia;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- SISTEMA LLANQUIHUE TOUR ---");

        Direccion dir1 = new Direccion("Av. Los Volcanes 123", "Llanquihue");
        Direccion dir2 = new Direccion("Calle del Lago 456", "Frutillar");

        Persona cliente = new Persona("11.111.111-1", "Matias Fernandez", dir1);

        Guia guia1 = new Guia("22.222.222-2", "Arturo Vidal", dir2, "Turismo de Aventura");

        Guia guia2 = new Guia("33.333.333-3", "Will Ospreay", dir1, "Rutas Gastronómicas");

        System.out.println("\nRegistro de Personas en el sistema:");
        System.out.println(cliente.toString());
        System.out.println(guia1);
        System.out.println(guia2);
    }
}