package com.ebac.practicaM62.dto;

public class Producto {
    private String Codigo;
    private String Marca;
    private String Modelo;
    private int Memoria;
    private String Color;
    private int Cantidad;
    private String Precio;

    public void setCodigo(String codigo) {
        Codigo = codigo;
    }

    public void setMarca(String marca) {
        Marca = marca;
    }

    public void setModelo(String modelo) {
        Modelo = modelo;
    }

    public void setMemoria(int memoria) {
        Memoria = memoria;
    }

    public void setColor(String color) {
        Color = color;
    }

    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }

    public void setPrecio(String precio) {
        Precio = precio;
    }

    public String getCodigo() {
        return Codigo;
    }

    public String getMarca() {
        return Marca;
    }

    public String getModelo() {
        return Modelo;
    }

    public int getMemoria() {
        return Memoria;
    }

    public String getColor() {
        return Color;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public String getPrecio() {
        return Precio;
    }
}
