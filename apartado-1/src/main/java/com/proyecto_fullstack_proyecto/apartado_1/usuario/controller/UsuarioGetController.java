package com.proyecto_fullstack_proyecto.apartado_1.usuario.controller;

import com.proyecto_fullstack_proyecto.apartado_1.usuario.modelo.Usuario;
import com.proyecto_fullstack_proyecto.apartado_1.usuario.servicio.UsuarioServicio;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Optional;

/**
 * Apartado 2 - Controlador GET
 * RF: Obtener usuarios (todos o por ID)
 */
@RestController
public class UsuarioGetController {
    
    /**
     * GET /usuarios
     * Obtiene todos los usuarios registrados
     */
    @GetMapping("/usuarios")
    public List<Usuario> obtenerTodos() {
        return UsuarioServicio.obtenerTodos();
    }
    
    /**
     * GET /usuarios/{id}
     * Obtiene un usuario específico por su ID
     */
    @GetMapping("/usuarios/{id}")
    public Object obtenerPorId(@PathVariable int id) {
        Optional<Usuario> usuario = UsuarioServicio.obtenerPorId(id);
        if (usuario.isPresent()) {
            return usuario.get();
        } else {
            return "{\"mensaje\": \"Usuario no encontrado\", \"id\": " + id + "}";
        }
    }
    
    /**
     * GET /usuarios/contar
     * Obtiene la cantidad total de usuarios
     */
    @GetMapping("/usuarios/estadisticas/contar")
    public Object contarUsuarios() {
        return "{\"total_usuarios\": " + UsuarioServicio.contar() + "}";
    }
}
