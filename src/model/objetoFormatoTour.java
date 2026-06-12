package model;

public class objetoFormatoTour {//Clase que contiene el objeto formato
    //1. Parámetros
    private String nombre;
    private String tipo;
    private int precio;

    //2. Contructores
    public objetoFormatoTour() {
    }

    public objetoFormatoTour(String nombre, String tipo, int precio) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
    }

    //3. Getters and Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    //4. toString
    @Override
    public String toString() {
        return "Nombre del tour: " + nombre + " | Tipo de tour: " + tipo + " | Precio del tour: $" + precio;
    }
}
