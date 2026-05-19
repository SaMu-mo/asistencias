package com.krakedev.asistencias.controller;

import com.krakedev.asistencias.model.Estudiante;
import com.krakedev.asistencias.service.ServicioEstudiantes;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/estudiantes")
public class ControladorEstudiantes {

    private final ServicioEstudiantes servicioEstudiantes;

    public ControladorEstudiantes(ServicioEstudiantes servicioEstudiantes) {
        this.servicioEstudiantes = servicioEstudiantes;
    }

    @PostMapping
    public Estudiante agregar(@RequestBody Estudiante estudiante) {
        servicioEstudiantes.agregar(estudiante);
        return estudiante;
    }

    @GetMapping("/{cedula}")
    public Estudiante buscar(@PathVariable String cedula) {
        return servicioEstudiantes.buscarPorCedula(cedula);
    }

    @GetMapping
    public ArrayList<Estudiante> listar() {
        return servicioEstudiantes.listar();
    }

    @PutMapping("/{cedula}")
    public Estudiante actualizar(@PathVariable String cedula, @RequestBody Estudiante nuevo) {
        servicioEstudiantes.actualizar(cedula, nuevo);
        return servicioEstudiantes.buscarPorCedula(cedula);
    }

    @DeleteMapping("/{cedula}")
    public String eliminar(@PathVariable String cedula) {
        servicioEstudiantes.eliminar(cedula);
        return "Estudiante eliminado: " + cedula;
    }
}