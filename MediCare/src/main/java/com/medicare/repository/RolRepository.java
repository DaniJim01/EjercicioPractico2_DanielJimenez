package com.medicare.repository;

import com.medicare.domain.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolRepository extends JpaRepository<Rol, Long> {

    // Consulta derivada: buscar rol por nombre exacto
    Optional<Rol> findByNombre(String nombre);
}
