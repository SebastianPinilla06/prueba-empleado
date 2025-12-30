package com.prueba.empleado.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main class for the REST Employee Service application.
 * 
 * This class bootstraps the Spring Boot application and
 * enables component scanning for the REST layer.
 */
@SpringBootApplication
public class EmpleadoRestServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmpleadoRestServiceApplication.class, args);
    }
}
