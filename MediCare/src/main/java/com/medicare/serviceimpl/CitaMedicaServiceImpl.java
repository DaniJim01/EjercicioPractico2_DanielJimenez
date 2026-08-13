package com.medicare.serviceimpl;

import com.medicare.domain.CitaMedica;
import com.medicare.repository.CitaMedicaRepository;
import com.medicare.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class CitaMedicaServiceImpl implements CitaMedicaService {

    private final CitaMedicaRepository citaMedicaRepository;

    @Autowired
    public CitaMedicaServiceImpl(CitaMedicaRepository citaMedicaRepository) {
        this.citaMedicaRepository = citaMedicaRepository;
    }

    @Override
    public List<CitaMedica> listarTodas() {
        return citaMedicaRepository.findAll();
    }

    @Override
    public Optional<CitaMedica> obtenerPorId(Long id) {
        return citaMedicaRepository.findById(id);
    }

    @Override
    public CitaMedica guardar(CitaMedica cita) {
        return citaMedicaRepository.save(cita);
    }

    @Override
    public void eliminar(Long id) {
        citaMedicaRepository.deleteById(id);
    }

    @Override
    public List<CitaMedica> buscarPorEstado(Boolean activa) {
        return citaMedicaRepository.findByActiva(activa);
    }

    @Override
    public List<CitaMedica> buscarPorRangoFechas(LocalDate inicio, LocalDate fin) {
        return citaMedicaRepository.findByFechaBetween(inicio, fin);
    }

    @Override
    public List<CitaMedica> buscarPorEspecialidad(String especialidad) {
        return citaMedicaRepository.findByEspecialidadContainingIgnoreCase(especialidad);
    }

    @Override
    public Long contarActivas() {
        return citaMedicaRepository.contarCitasActivas();
    }
}
