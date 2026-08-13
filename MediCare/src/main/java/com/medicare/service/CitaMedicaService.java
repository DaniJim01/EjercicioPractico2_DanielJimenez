package com.medicare.service;

import com.medicare.domain.CitaMedica;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CitaMedicaService {

    List<CitaMedica> listarTodas();

    Optional<CitaMedica> obtenerPorId(Long id);

    CitaMedica guardar(CitaMedica cita);

    void eliminar(Long id);

    List<CitaMedica> buscarPorEstado(Boolean activa);

    List<CitaMedica> buscarPorRangoFechas(LocalDate inicio, LocalDate fin);

    List<CitaMedica> buscarPorEspecialidad(String especialidad);

    Long contarActivas();
}
