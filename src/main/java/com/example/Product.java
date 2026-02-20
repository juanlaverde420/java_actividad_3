package com.example;

public class Product {
    private String id;
    private String name;
    private double price;
    private int stock;

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public int getStock() {
        return stock;
    }

   public void setId(String id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }

     // toString
     public String toString() {
        return "Producto[ID: " + id +
               ", Nombre: " + name +
               ", Precio: " + price +
               ", Stock: " + stock + "]";
    }
    public class Main {

    public static void main(String[] args) {

        // Crear dos objetos
        Product p1 = new Product();
        Product p2 = new Product();

        // Modificar atributos usando setters
        p1.setId("P001");
        p1.setName("Laptop");
        p1.setPrice(1500.0);
        p1.setStock(10);

        p2.setId("P002");
        p2.setName("Mouse");
        p2.setPrice(50.0);
        p2.setStock(100);

        // Imprimir usando getters (al menos dos por objeto)

        System.out.println("Producto 1:");
        System.out.println("Nombre: " + p1.getName());
        System.out.println("Precio: " + p1.getPrice());

        System.out.println();

        System.out.println("Producto 2:");
        System.out.println("Nombre: " + p2.getName());
        System.out.println("Stock: " + p2.getStock());
    }
}
}
