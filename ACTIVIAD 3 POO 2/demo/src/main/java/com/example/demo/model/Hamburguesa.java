package com.example.demo.model;
import java.util.ArrayList;
import java.util.List;

public class Hamburguesa extends ProductoMenu implements Personalizable {

    private String tipoCarne;
    private List<String> extras = new ArrayList<>();

    public Hamburguesa(String nombre, int precioBase, String tipoCarne) {
        super(nombre, precioBase);
        this.tipoCarne = tipoCarne;
    }

    public void agregarExtra(String extra) {
        extras.add(extra);
    }

    @Override
    public void personalizar() {
        System.out.println("Personalizando hamburguesa...");
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Hamburguesa: " + nombre + " (" + tipoCarne + ")");
        System.out.println("Extras: " + extras);
    }

    @Override
    public int calcularPrecioFinal() {
        return precioBase + (extras.size() * 1000);
    }

    public String getTipoCarne() {
        return tipoCarne;
    }

    public List<String> getExtras() {
        return extras;
    }
}

