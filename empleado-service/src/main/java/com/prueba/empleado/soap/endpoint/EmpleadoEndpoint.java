package com.prueba.empleado.soap.endpoint;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.prueba.empleado.soap.entity.EmpleadoEntity;
import com.prueba.empleado.soap.repository.EmpleadoRepository;
import com.prueba.empleado.soap.ws.EmpleadoRequest;
import com.prueba.empleado.soap.ws.EmpleadoResponse;

/**
 * SOAP Endpoint for Employee operations.
 */
@Endpoint
public class EmpleadoEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/empleado";

    private final EmpleadoRepository empleadoRepository;

    /**
     * Constructor injection.
     */
    public EmpleadoEndpoint(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    /**
     * SOAP operation to save an employee.
     */
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "EmpleadoRequest")
    @ResponsePayload
    public EmpleadoResponse guardarEmpleado(@RequestPayload EmpleadoRequest request) {

        // Map SOAP request to entity
        EmpleadoEntity entity = new EmpleadoEntity();
        entity.setNombres(request.getNombres());
        entity.setApellidos(request.getApellidos());
        entity.setTipoDocumento(request.getTipoDocumento());
        entity.setNumeroDocumento(request.getNumeroDocumento());
        entity.setFechaNacimiento(request.getFechaNacimiento());
        entity.setFechaVinculacion(request.getFechaVinculacion());
        entity.setCargo(request.getCargo());
        entity.setSalario(request.getSalario());

        // Save to database
        empleadoRepository.save(entity);

        // Build response
        EmpleadoResponse response = new EmpleadoResponse();
        response.setMensaje("Employee saved successfully");

        return response;
    }
}
