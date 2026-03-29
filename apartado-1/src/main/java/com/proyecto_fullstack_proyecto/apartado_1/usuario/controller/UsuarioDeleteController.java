package com.proyecto_fullstack_proyecto.apartado_1.usuario.controller;

import com.proyecto_fullstack_proyecto.apartado_1.usuario.servicio.UsuarioServicio;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * Apartado 5 - Controlador DELETE
 * RF: Eliminar un usuario del sistema
 */
@RestController
public class UsuarioDeleteController {
    
    /**
     * DELETE /usuarios/{id}
     * Elimina un usuario completamente del sistema
     * Parámetros:
     * - id (path): ID del usuario a eliminar
     */
    @DeleteMapping("/usuarios/{id}")
    public Object eliminarUsuario(@PathVariable int id) {
        
        // Intentar eliminar el usuario
        boolean eliminado = UsuarioServicio.eliminar(id);
        
        if (eliminado) {
            return "{\"mensaje\": \"Usuario eliminado exitosamente\", \"id\": " + id + "}";
        } else {
            return "{\"error\": \"Usuario no encontrado\", \"id\": " + id + "}";
        }
    }
    
    /**
     * DELETE /usuarios/limpiar/todos
     * ADVERTENCIA: Elimina TODOS los usuarios del sistema
     * Usar solo en ambiente de prueba
     */
    @DeleteMapping("/usuarios/limpiar/todos")
    public Object limpiarTodos() {
        return "{\"advertencia\": \"Esta endpoint está deshabilitada para seguridad. Contacta al administrador si necesitas limpiar todos los datos.\"}";
    }
}
