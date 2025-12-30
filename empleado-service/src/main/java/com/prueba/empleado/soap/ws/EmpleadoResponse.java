package com.prueba.empleado.soap.ws;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * SOAP response object for Employee service.
 */
@XmlRootElement(name = "EmpleadoResponse", namespace = "http://example.com/empleado")
@XmlAccessorType(XmlAccessType.FIELD)
public class EmpleadoResponse {

    private String mensaje;

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}

