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
    private String apellidoCliente;
    private String email;
    private String telefono;
    private String residencia;
    private String fechaCreacion;
    
    // TODO: Agregar más atributos aquí para escalabilidad
    // Ejemplo: 
    // private String estado;
    // private String genero;
    // private LocalDate fechaNacimiento;
    
    /**
     * Constructor completo
     */
    public Usuario(int idCliente, String nombreCliente, String apellidoCliente, 
                   String email, String telefono, String residencia) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.apellidoCliente = apellidoCliente;
        this.email = email;
        this.telefono = telefono;
        this.residencia = residencia;
        // Generar fecha de creación automáticamente en formato legible
        this.fechaCreacion = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    /**
     * Constructor con fecha personalizada
     */
    public Usuario(int idCliente, String nombreCliente, String apellidoCliente, 
                   String email, String telefono, String residencia, String fechaCreacion) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.apellidoCliente = apellidoCliente;
        this.email = email;
        this.telefono = telefono;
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
    
    public String getApellidoCliente() {
        return apellidoCliente;
    }
    
    public void setApellidoCliente(String apellidoCliente) {
        this.apellidoCliente = apellidoCliente;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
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
                ", apellidoCliente='" + apellidoCliente + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                ", residencia='" + residencia + '\'' +
                ", fechaCreacion='" + fechaCreacion + '\'' +
                '}';
    }
}
