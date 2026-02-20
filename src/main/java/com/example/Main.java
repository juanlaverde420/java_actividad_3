package com.example;

public class Main {
    public static void main(String[] args) {
        // 1. Creamos el objeto (está vacío por ahora)
        Computador miPC = new Computador();

        // 2. Le asignamos valores a mano uno por uno
        miPC.marca = "HP";
        miPC.procesador = "Intel i5";
        miPC.memoriaRAM = 8;
        miPC.estaEncendido = false;

        // 3. Ahora sí podemos usar los métodos
        miPC.mostrarEspecificaciones();
        miPC.encender();
    }
}