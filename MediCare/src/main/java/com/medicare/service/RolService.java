package com.medicare.service;

import com.medicare.domain.Rol;

import java.util.List;
import java.util.Optional;

public interface RolService {

    List<Rol> listarTodos();

    Optional<Rol> obtenerPorId(Long id);

    Rol guardar(Rol rol);

    void eliminar(Long id);

    Optional<Rol> buscarPorNombre(String nombre);
}
