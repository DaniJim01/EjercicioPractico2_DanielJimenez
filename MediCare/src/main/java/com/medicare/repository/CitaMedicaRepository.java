package com.medicare.repository;

import com.medicare.domain.CitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Long> {

    // 1. Consulta derivada: citas segun su estado (activas/inactivas)
    List<CitaMedica> findByActiva(Boolean activa);

    // 2. Consulta derivada: citas dentro de un rango de fechas
    List<CitaMedica> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin);

    // 3. Consulta derivada: coincidencia parcial en el nombre de la especialidad
    List<CitaMedica> findByEspecialidadContainingIgnoreCase(String especialidad);

    // 4. Consulta personalizada @Query: cuenta las citas activas
    @Query("SELECT COUNT(c) FROM CitaMedica c WHERE c.activa = true")
    Long contarCitasActivas();

    // 5. Consulta personalizada @Query: citas ordenadas por fecha mas proxima primero
    @Query("SELECT c FROM CitaMedica c WHERE c.activa = true ORDER BY c.fecha ASC")
    List<CitaMedica> listarCitasActivasOrdenadas();
}
