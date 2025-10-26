package com.figuras;

public class Main {
    public static void main(String[] args) {
        Figura circulo = new Circulo(5);
        Figura rectangulo = new Rectangulo(4, 6);
        Figura triangulo = new Triangulo(3, 4, 5, 4);

        Figura[] figuras = {circulo, rectangulo, triangulo};

        System.out.println("=== Cálculo de Figuras Geométricas ===");
        for (Figura f : figuras) {
            System.out.println(f.getNombre() + " - Área: " + f.calcularArea() + ", Perímetro: " + f.calcularPerimetro());
        }
    }
}
