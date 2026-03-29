package com.proyecto_fullstack_proyecto.apartado_1.usuario.controller;

import com.proyecto_fullstack_proyecto.apartado_1.usuario.modelo.Usuario;
import com.proyecto_fullstack_proyecto.apartado_1.usuario.servicio.UsuarioServicio;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Apartado 3 - Controlador POST
 * RF: Crear nuevo usuario
 */
@RestController
public class UsuarioPostController {
    
    /**
     * POST /usuarios/crear
     * Crea un nuevo usuario con los parámetros enviados
     * Parámetros:
     * - nombreCliente: nombre del cliente
     * - apellidoCliente: apellido del cliente
     * - email: email del cliente
     * - telefono: teléfono del cliente
     * - residencia: lugar de residencia del cliente
     */
    @PostMapping("/usuarios/crear")
    public Object crearUsuario(
            @RequestParam String nombreCliente,
            @RequestParam String apellidoCliente,
            @RequestParam String email,
            @RequestParam String telefono,
            @RequestParam String residencia) {
        
        // Validar que los parámetros no estén vacíos
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            return "{\"error\": \"El nombre del cliente es requerido\"}";
        }
        if (apellidoCliente == null || apellidoCliente.trim().isEmpty()) {
            return "{\"error\": \"El apellido del cliente es requerido\"}";
        }
        if (email == null || email.trim().isEmpty()) {
            return "{\"error\": \"El email es requerido\"}";
        }
        if (telefono == null || telefono.trim().isEmpty()) {
            return "{\"error\": \"El teléfono es requerido\"}";
        }
        if (residencia == null || residencia.trim().isEmpty()) {
            return "{\"error\": \"La residencia es requerida\"}";
        }
        
        // Crear el usuario
        Usuario nuevoUsuario = UsuarioServicio.crear(nombreCliente, apellidoCliente, email, telefono, residencia);
        
        return "{\"mensaje\": \"Usuario creado exitosamente\", \"usuario\": " + 
               convertToJson(nuevoUsuario) + "}";
    }
    
    /**
     * Método auxiliar para convertir Usuario a JSON (sin librerías externas)
     */
    private String convertToJson(Usuario usuario) {
        return "{\"idCliente\": " + usuario.getIdCliente() + 
               ", \"nombreCliente\": \"" + usuario.getNombreCliente() + 
               "\", \"apellidoCliente\": \"" + usuario.getApellidoCliente() + 
               "\", \"email\": \"" + usuario.getEmail() + 
               "\", \"telefono\": \"" + usuario.getTelefono() + 
               "\", \"residencia\": \"" + usuario.getResidencia() + 
               "\", \"fechaCreacion\": \"" + usuario.getFechaCreacion() + "\"}";
    }
}
