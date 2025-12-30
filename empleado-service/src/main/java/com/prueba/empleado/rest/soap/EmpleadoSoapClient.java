package com.prueba.empleado.rest.soap;

import org.springframework.stereotype.Component;
import org.springframework.ws.client.core.WebServiceTemplate;

import com.prueba.empleado.soap.ws.EmpleadoRequest;
import com.prueba.empleado.soap.ws.EmpleadoResponse;

@Component
public class EmpleadoSoapClient {

    private final WebServiceTemplate webServiceTemplate;

    public EmpleadoSoapClient(WebServiceTemplate webServiceTemplate) {
        this.webServiceTemplate = webServiceTemplate;
    }

    public EmpleadoResponse enviarEmpleado(EmpleadoRequest request) {
        return (EmpleadoResponse) webServiceTemplate
                .marshalSendAndReceive("http://localhost:8082/ws", request);
    }
}
