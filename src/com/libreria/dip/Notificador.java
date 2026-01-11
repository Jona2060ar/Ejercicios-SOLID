package com.libreria.dip;

public class Notificador {
    private ServicioEmail servicio; // Depende de la interfaz
    
    public Notificador(ServicioEmail servicio) { 
        this.servicio = servicio; 
    }
    
    public void enviar(String mensaje) {
        servicio.enviarNotificacion(mensaje);
    }
}
