package com.proyecto_fullstack_proyecto.apartado_1.usuario.modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase que representa un Usuario del sistema
 * Contiene los atributos básicos del usuario y permite escalabilidad
 */
public class Usuario {
    
    // Atributos principales
    private int idCliente;
    private String nombreCliente;
    private String residencia;
    private String fechaCreacion;
    
    // TODO: Agregar más atributos aquí para escalabilidad
    // Ejemplo: 
    // private String email;
    // private String telefono;
    // private String estado;
    
    /**
     * Constructor completo
     */
    public Usuario(int idCliente, String nombreCliente, String residencia) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.residencia = residencia;
        // Generar fecha de creación automáticamente en formato legible
        this.fechaCreacion = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    /**
     * Constructor con fecha personalizada
     */
    public Usuario(int idCliente, String nombreCliente, String residencia, String fechaCreacion) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.residencia = residencia;
        this.fechaCreacion = fechaCreacion;
    }
    
    // Getters y Setters
    public int getIdCliente() {
        return idCliente;
    }
    
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
    
    public String getNombreCliente() {
        return nombreCliente;
    }
    
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
    
    public String getResidencia() {
        return residencia;
    }
    
    public void setResidencia(String residencia) {
        this.residencia = residencia;
    }
    
    public String getFechaCreacion() {
        return fechaCreacion;
    }
    
    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    @Override
    public String toString() {
        return "Usuario{" +
                "idCliente=" + idCliente +
                ", nombreCliente='" + nombreCliente + '\'' +
                ", residencia='" + residencia + '\'' +
                ", fechaCreacion='" + fechaCreacion + '\'' +
                '}';
    }
}
