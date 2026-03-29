package com.proyecto_fullstack_proyecto.apartado_1.Controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class proyectoController {

    @GetMapping("/hola")
    public String holaMundo(){
        return "Hola Mundo";
    }

}
