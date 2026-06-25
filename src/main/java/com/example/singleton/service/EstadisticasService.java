package com.example.singleton.service;

import org.springframework.stereotype.Service;

@Service
public class EstadisticasService {

    private int totalAprendices;
    private int totalInstructores;
    private int totalProgramas;

    public EstadisticasService() {
        System.out.println("Instancia única creada de EstadisticasService: " + this.hashCode());
    }

    public void incrementarAprendices() {
        totalAprendices++;
    }

    public void incrementarInstructores() {
        totalInstructores++;
    }

    public void incrementarProgramas() {
        totalProgramas++;
    }

    public int getTotalAprendices() {
        return totalAprendices;
    }

    public int getTotalInstructores() {
        return totalInstructores;
    }

    public int getTotalProgramas() {
        return totalProgramas;
    }

    public int getTotalConsultas() {
        return totalAprendices + totalInstructores + totalProgramas;
    }
}