package com.proyecto_fullstack_proyecto.apartado_1.usuario.controller;

import com.proyecto_fullstack_proyecto.apartado_1.usuario.modelo.Usuario;
import com.proyecto_fullstack_proyecto.apartado_1.usuario.servicio.UsuarioServicio;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Optional;

/**
 * Apartado 4 - Controlador PUT
 * RF: Actualizar información de un usuario existente
 */
@RestController
public class UsuarioPutController {
    
    /**
     * PUT /usuarios/{id}
     * Actualiza los datos de un usuario existente
     * Parámetros:
     * - id (path): ID del usuario a actualizar
     * - nombreCliente: nuevo nombre del cliente
     * - residencia: nueva residencia del cliente
     */
    @PutMapping("/usuarios/{id}")
    public Object actualizarUsuario(
            @PathVariable int id,
            @RequestParam String nombreCliente,
            @RequestParam String residencia) {
        
        // Validar que los parámetros no estén vacíos
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            return "{\"error\": \"El nombre del cliente es requerido\"}";
        }
        if (residencia == null || residencia.trim().isEmpty()) {
            return "{\"error\": \"La residencia es requerida\"}";
        }
        
        // Actualizar el usuario
        Optional<Usuario> usuarioActualizado = UsuarioServicio.actualizar(id, nombreCliente, residencia);
        
        if (usuarioActualizado.isPresent()) {
            return "{\"mensaje\": \"Usuario actualizado exitosamente\", \"usuario\": " + 
                   convertToJson(usuarioActualizado.get()) + "}";
        } else {
            return "{\"error\": \"Usuario no encontrado\", \"id\": " + id + "}";
        }
    }
    
    /**
     * Método auxiliar para convertir Usuario a JSON (sin librerías externas)
     */
    private String convertToJson(Usuario usuario) {
        return "{\"idCliente\": " + usuario.getIdCliente() + 
               ", \"nombreCliente\": \"" + usuario.getNombreCliente() + 
               "\", \"residencia\": \"" + usuario.getResidencia() + 
               "\", \"fechaCreacion\": \"" + usuario.getFechaCreacion() + "\"}";
    }
}
