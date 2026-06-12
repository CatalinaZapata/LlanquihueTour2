package ui;

import model.objetoFormatoTour;
import data.funcionGestorDatos;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        funcionGestorDatos func = new funcionGestorDatos();
        ArrayList<objetoFormatoTour> Tours = func.cargarTours("src/resources/tours.txt");

        System.out.println("\n--- CATALOGO COMPLETO ---");
        for (objetoFormatoTour objeto : Tours) {
            System.out.println(objeto.toString());
        }

        System.out.println("\n--- FILTRADO: TOURS DE NATURALEZA ---");
        for (objetoFormatoTour objeto : Tours) {
            if(objeto.getTipo().equalsIgnoreCase("Naturaleza")){
                System.out.println("Encontrado: " + objeto.getNombre());
            }
        }
    }
}