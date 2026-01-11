package com.libreria.lsp;

public abstract class ItemLibreria {
    protected String titulo;
    public abstract void mostrarInfo();

    public ItemLibreria(String titulo) {
        this.titulo = titulo;
    }
    
    
}
