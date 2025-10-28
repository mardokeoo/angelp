package com.example.demo.model;
public class Bebida extends ProductoMenu implements Personalizable {

    private String tamaño;
    private boolean conHielo;
    private boolean conAzucar;

    public Bebida(String nombre, int precioBase, String tamaño, boolean conHielo, boolean conAzucar) {
        super(nombre, precioBase);
        this.tamaño = tamaño;
        this.conHielo = conHielo;
        this.conAzucar = conAzucar;
    }

    @Override
    public void personalizar() {
        System.out.println("Personalizando bebida...");
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Bebida: " + nombre + " (" + tamaño + ")");
    }

    @Override
    public int calcularPrecioFinal() {
        return precioBase;
    }

    public String getTamaño() {
        return tamaño;
    }

    public boolean isConHielo() {
        return conHielo;
    }

    public boolean isConAzucar() {
        return conAzucar;
    }
}
