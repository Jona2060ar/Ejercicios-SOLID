package com.libreria.dip;

public class GmailService implements ServicioEmail {
    @Override
    public void enviarNotificacion(String msj) { System.out.println("Enviando Gmail: " + msj); }
}