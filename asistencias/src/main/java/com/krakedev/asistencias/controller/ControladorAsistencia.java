package com.krakedev.asistencias.controller;

import com.krakedev.asistencias.model.Asistencia;
import com.krakedev.asistencias.model.RegistroAsistencia;
import com.krakedev.asistencias.service.ServicioAsistencia;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/asistencias")
public class ControladorAsistencia {

    private final ServicioAsistencia servicioAsistencia;

    public ControladorAsistencia(ServicioAsistencia servicioAsistencia) {
        this.servicioAsistencia = servicioAsistencia;
    }

    @PostMapping("/{cedula}")
    public RegistroAsistencia registrar(@PathVariable String cedula) {
        return servicioAsistencia.registrarAsistencia(cedula);
    }

    @GetMapping("/{cedula}")
    public ArrayList<Asistencia> consultar(@PathVariable String cedula) {
        return servicioAsistencia.consultarAsistencia(cedula);
    }
}