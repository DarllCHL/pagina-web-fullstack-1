package com.proyecto_fullstack_proyecto.apartado_1.usuario.servicio;

import com.proyecto_fullstack_proyecto.apartado_1.usuario.modelo.Usuario;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Servicio que gestiona las operaciones CRUD de Usuarios
 * Mantiene los datos en memoria (sin base de datos por ahora)
 */
public class UsuarioServicio {
    
    // Simulamos una base de datos en memoria
    private static List<Usuario> usuarios = new ArrayList<>();
    private static int contadorId = 1;
    
    static {
        // Datos de prueba iniciales
        usuarios.add(new Usuario(contadorId++, "Juan", "Pérez", "juan@email.com", "+56912345678", "Santiago, Chile"));
        usuarios.add(new Usuario(contadorId++, "María", "García", "maria@email.com", "+56987654321", "Valparaíso, Chile"));
        usuarios.add(new Usuario(contadorId++, "Carlos", "López", "carlos@email.com", "+56956789012", "Concepción, Chile"));
    }
    
    /**
     * Obtener todos los usuarios
     */
    public static List<Usuario> obtenerTodos() {
        return new ArrayList<>(usuarios);
    }
    
    /**
     * Obtener un usuario por ID
     */
    public static Optional<Usuario> obtenerPorId(int id) {
        return usuarios.stream()
                .filter(u -> u.getIdCliente() == id)
                .findFirst();
    }
    
    /**
     * Crear un nuevo usuario
     */
    public static Usuario crear(String nombreCliente, String apellidoCliente, 
                                String email, String telefono, String residencia) {
        Usuario nuevoUsuario = new Usuario(contadorId++, nombreCliente, apellidoCliente, 
                                          email, telefono, residencia);
        usuarios.add(nuevoUsuario);
        return nuevoUsuario;
    }
    
    /**
     * Actualizar un usuario existente
     */
    public static Optional<Usuario> actualizar(int id, String nombreCliente, String apellidoCliente,
                                               String email, String telefono, String residencia) {
        Optional<Usuario> usuarioOptional = obtenerPorId(id);
        if (usuarioOptional.isPresent()) {
            Usuario usuario = usuarioOptional.get();
            usuario.setNombreCliente(nombreCliente);
            usuario.setApellidoCliente(apellidoCliente);
            usuario.setEmail(email);
            usuario.setTelefono(telefono);
            usuario.setResidencia(residencia);
            return Optional.of(usuario);
        }
        return Optional.empty();
    }
    
    /**
     * Eliminar un usuario por ID
     */
    public static boolean eliminar(int id) {
        return usuarios.removeIf(u -> u.getIdCliente() == id);
    }
    
    /**
     * Obtener la cantidad de usuarios
     */
    public static int contar() {
        return usuarios.size();
    }
}
