package com.example.singleton.controller;

import com.example.singleton.service.EstadisticasService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class EstadisticasController {

    private final EstadisticasService estadisticasService;

    public EstadisticasController(EstadisticasService estadisticasService) {
        this.estadisticasService = estadisticasService;
    }

    @GetMapping("/estadisticas")
    public Map<String, Integer> obtenerEstadisticas() {
        Map<String, Integer> estadisticas = new HashMap<>();
        estadisticas.put("consultasAprendices", estadisticasService.getTotalAprendices());
        estadisticas.put("consultasInstructores", estadisticasService.getTotalInstructores());
        estadisticas.put("consultasProgramas", estadisticasService.getTotalProgramas());
        estadisticas.put("totalConsultas", estadisticasService.getTotalConsultas());
        return estadisticas;
    }
}