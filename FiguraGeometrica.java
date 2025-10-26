package com.figuras;

public abstract class FiguraGeometrica implements Figura {

    protected String nombre;

    public FiguraGeometrica(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    // Métodos abstractos a implementar por las subclases
    public abstract double calcularArea();
    public abstract double calcularPerimetro();

    @Override
    public String toString() {
        return nombre + " - Área: " + calcularArea() + ", Perímetro: " + calcularPerimetro();
    }
}
