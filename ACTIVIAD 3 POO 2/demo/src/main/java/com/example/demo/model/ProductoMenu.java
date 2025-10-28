package com.example.demo.model;

public abstract class ProductoMenu {
    protected String nombre;
    protected int precioBase;

    public ProductoMenu(String nombre, int precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public abstract void mostrarDetalle();
    public abstract int calcularPrecioFinal();
}