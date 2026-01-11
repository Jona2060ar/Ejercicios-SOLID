package com.libreria.lsp;

public class LibroFisico extends ItemLibreria {
    @Override
    public void mostrarInfo() { System.out.println("Libro Físico: " + titulo); }

    public LibroFisico(String titulo) {
        super(titulo);
    }
    
    
}
