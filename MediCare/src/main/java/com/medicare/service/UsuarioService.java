package com.medicare.service;

import com.medicare.domain.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {

    List<Usuario> listarTodos();

    Optional<Usuario> obtenerPorId(Long id);

    Optional<Usuario> buscarPorEmail(String email);

    List<Usuario> buscarPorRol(String nombreRol);

    Usuario registrarUsuario(Usuario usuario);

    Usuario actualizar(Usuario usuario);

    void eliminar(Long id);

    Long contarActivosPorRol(String nombreRol);
}
