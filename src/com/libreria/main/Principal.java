package com.libreria.main;

import com.libreria.srp.*;
import com.libreria.ocp.*;
import com.libreria.lsp.*;
import com.libreria.isp.*;
import com.libreria.dip.*;

public class Principal {
    public static void main(String[] args) {
        System.out.println("--- EJECUCIÓN DE PRINCIPIOS SOLID - CASO LIBRERÍA ---");
        
        
        Libro libro1 = new Libro("Cien Años de Soledad", "Gabriel García Márquez");
        LibroRepositorio repo = new LibroRepositorio();
        repo.guardarEnBD(libro1); 
        
        double precioBase = 20.0;
        DescuentoNavidad  navidad= new DescuentoNavidad();
        System.out.println("Precio con Descuento Navidad: $" + navidad.aplicar(precioBase));
       
        
        ItemLibreria item = new LibroFisico("Don Quijote");
        item.mostrarInfo(); 
        
        UsuarioNormal cliente = new UsuarioNormal();
        cliente.buscar(); 
        
        ServicioEmail gmail = new GmailService();
        Notificador notificador = new Notificador(gmail);
        notificador.enviar("Su pedido de libro está listo."); 
        

        System.out.println("-----------------------------------------------------");
    }
}