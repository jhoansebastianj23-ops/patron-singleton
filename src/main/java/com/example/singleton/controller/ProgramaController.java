package com.example.singleton.controller;

import com.example.singleton.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProgramaController {

    private final EstadisticasService estadisticasService;

    public ProgramaController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping("/programas")
    public String obtenerProgramas() {
        estadisticasService.incrementarProgramas();
        return "Consulta de programas realizada";
    }
}