package com.prueba.empleado.rest.controller;

import java.time.Period;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba.empleado.rest.dto.EmpleadoDTO;
import com.prueba.empleado.rest.service.EmpleadoService;
import com.prueba.empleado.rest.soap.EmpleadoSoapClient;
import com.prueba.empleado.soap.ws.EmpleadoRequest;

/**
 * REST controller that exposes employee operations.
 */
@RestController
@RequestMapping("/api/empleado")
public class EmpleadoController {

    private final EmpleadoService service;
    private final EmpleadoSoapClient soapClient;

    public EmpleadoController(EmpleadoService service, EmpleadoSoapClient soapClient) {
        this.service = service;
        this.soapClient = soapClient;
    }

    @GetMapping
    public Map<String, Object> crearEmpleado(@RequestBody EmpleadoDTO dto) {

        service.validarEmpleado(dto);

        Period edad = service.calcularEdad(dto.getFechaNacimiento());
        Period vinculacion = service.calcularVinculacion(dto.getFechaVinculacion());

        EmpleadoRequest soapRequest = new EmpleadoRequest();
        soapRequest.setNombres(dto.getNombres());
        soapRequest.setApellidos(dto.getApellidos());
        soapRequest.setTipoDocumento(dto.getTipoDocumento());
        soapRequest.setNumeroDocumento(dto.getNumeroDocumento());
        soapRequest.setFechaNacimiento(dto.getFechaNacimiento());
        soapRequest.setFechaVinculacion(dto.getFechaVinculacion());
        soapRequest.setCargo(dto.getCargo());
        soapRequest.setSalario(dto.getSalario());

        soapClient.enviarEmpleado(soapRequest);

        Map<String, Object> response = new HashMap<>();
        response.put("edad", edad);
        response.put("tiempoVinculacion", vinculacion);

        return response;
    }
}

