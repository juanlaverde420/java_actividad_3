package com.example;

public class Computador {
    // 1. ATRIBUTOS
    String marca;
    String procesador;
    int memoriaRAM;
    boolean estaEncendido;

    // 2. MÉTODOS
    public void encender() {
        estaEncendido = true;
        System.out.println("El computador " + marca + " se ha encendido.");
    }

    public void mostrarEspecificaciones() {
        System.out.println("--- Especificaciones ---");
        System.out.println("Marca: " + marca);
        System.out.println("Procesador: " + procesador);
        System.out.println("RAM: " + memoriaRAM + "GB");
        System.out.println("------------------------");
    }
}
