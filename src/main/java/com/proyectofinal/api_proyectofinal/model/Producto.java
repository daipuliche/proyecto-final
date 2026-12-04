package com.proyectofinal.api_proyectofinal.model;




public class Producto {


    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private String categoria;

    
    public Producto(String nombre, double precio, int stock, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }


    public Producto() {
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    //tostring: sobreescribe el método heredado de Object, sirve para mostrar el producto en consola
    @Override
    public String toString() {
        return  "* ID: " + id + "\n" +

                "- Nombre: " + nombre + "\n" +
                "- Precio: " + precio + "\n" +
                "- Stock: " + stock + "\n" +
                "- Categoría: " + categoria + "\n";
    }

    public void mostrar() {
        System.out.println("* ID: " + id + "\n" + 
            "- Nombre: " + nombre + "\n" +
            "- Precio: " + precio + "\n" +
            "- Stock: " + stock + "\n" +
            "- Categoría: " + categoria + "\n");

    }


}