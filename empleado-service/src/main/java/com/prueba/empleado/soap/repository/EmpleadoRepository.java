package com.prueba.empleado.soap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prueba.empleado.soap.entity.EmpleadoEntity;

/**
 * Repository interface for Employee persistence.
 * Spring Data JPA automatically provides CRUD operations.
 */
@Repository
public interface EmpleadoRepository extends JpaRepository<EmpleadoEntity, Long> {
}

