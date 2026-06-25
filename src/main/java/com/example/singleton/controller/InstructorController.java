package com.example.singleton.controller;

import com.example.singleton.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InstructorController {

    private final EstadisticasService estadisticasService;

    public InstructorController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping("/instructores")
    public String obtenerInstructores() {
        estadisticasService.incrementarInstructores();
        return "Consulta de instructores realizada";
    }
}