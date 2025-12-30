package com.prueba.empleado.rest.service;

import java.time.LocalDate;
import java.time.Period;

import org.springframework.stereotype.Service;

import com.prueba.empleado.rest.dto.EmpleadoDTO;

@Service
public class EmpleadoService {

    public void validarEmpleado(EmpleadoDTO dto) {

        if (dto == null) {
            throw new IllegalArgumentException("Información del empleado es requerida");
        }

        if (dto.getNombres() == null || dto.getNombres().isBlank()) {
            throw new IllegalArgumentException("Nombres son requeridos");
        }

        if (dto.getFechaNacimiento() == null) {
            throw new IllegalArgumentException("Fecha de cumpleaños es requerido");
        }

        Period edad = Period.between(dto.getFechaNacimiento(), LocalDate.now());

        if (edad.getYears() < 18) {
            throw new IllegalArgumentException("El empleado debe ser mayor de edad");
        }
    }

    public Period calcularEdad(LocalDate fechaNacimiento) {
        return Period.between(fechaNacimiento, LocalDate.now());
    }

    public Period calcularVinculacion(LocalDate fechaVinculacion) {
        return Period.between(fechaVinculacion, LocalDate.now());
    }
}
