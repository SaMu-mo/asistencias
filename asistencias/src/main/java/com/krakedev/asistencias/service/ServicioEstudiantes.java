package com.krakedev.asistencias.service;

import com.krakedev.asistencias.model.Estudiante;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
public class ServicioEstudiantes {

    private ArrayList<Estudiante> estudiantes = new ArrayList<>();

    public void agregar(Estudiante estudiante) {
        if (buscarPorCedula(estudiante.getCedula()) == null) {
            estudiantes.add(estudiante);
        }
    }

    public Estudiante buscarPorCedula(String cedula) {
        for (Estudiante e : estudiantes) {
            if (e.getCedula().equals(cedula)) {
                return e;
            }
        }
        return null;
    }

    public void eliminar(String cedula) {
        estudiantes.removeIf(e -> e.getCedula().equals(cedula));
    }

    public void actualizar(String cedula, Estudiante nuevo) {
        Estudiante existente = buscarPorCedula(cedula);
        if (existente != null) {
            existente.setNombre(nuevo.getNombre());
            existente.setApellido(nuevo.getApellido());
        }
    }

    public ArrayList<Estudiante> listar() {
        return estudiantes;
    }
}