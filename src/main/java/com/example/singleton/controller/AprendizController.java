package com.example.singleton.controller;

import com.example.singleton.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AprendizController {

    private final EstadisticasService estadisticasService;

    public AprendizController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping("/aprendices")
    public String obtenerAprendices() {
        estadisticasService.incrementarAprendices();
        return "Consulta de aprendices realizada";
    }
}