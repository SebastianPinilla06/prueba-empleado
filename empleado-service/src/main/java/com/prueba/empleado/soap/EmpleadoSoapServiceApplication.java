package com.prueba.empleado.soap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main class for the SOAP Employee Service application.
 * This class boots the Spring context and starts the embedded server.
 */
@SpringBootApplication
public class EmpleadoSoapServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmpleadoSoapServiceApplication.class, args);
    }
}
