package com.example.as_guilherme_dasilva_20112025.models;

public class Excusa {

    int id;
    String excusa;
    String categoria;

    public Excusa(int id, String excusa, String categoria) {
        this.id = id;
        this.excusa = excusa;
        this.categoria = categoria;
    }

    public int getId() { return id; }
    public String getExcusa() { return excusa; }
    public String getCategoria() { return categoria; }
}

