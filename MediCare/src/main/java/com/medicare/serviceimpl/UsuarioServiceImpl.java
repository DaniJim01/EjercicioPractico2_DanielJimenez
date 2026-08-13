package com.medicare.serviceimpl;

import com.medicare.domain.Usuario;
import com.medicare.repository.UsuarioRepository;
import com.medicare.service.EmailService;
import com.medicare.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final EmailService emailService;

    @Autowired
    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, EmailService emailService) {
        this.usuarioRepository = usuarioRepository;
        this.emailService = emailService;
    }

    @Override
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    @Override
    public Optional<Usuario> obtenerPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    @Override
    public List<Usuario> buscarPorRol(String nombreRol) {
        return usuarioRepository.findByRol_Nombre(nombreRol);
    }

    @Override
    public Usuario registrarUsuario(Usuario usuario) {
        usuario.setActivo(true);
        Usuario guardado = usuarioRepository.save(usuario);

        // Envio de correo de bienvenida (Spring Mail) al registrar un usuario nuevo
        emailService.enviarCorreoBienvenida(guardado.getEmail(), guardado.getNombre());

        return guardado;
    }

    @Override
    public Usuario actualizar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }

    @Override
    public Long contarActivosPorRol(String nombreRol) {
        return usuarioRepository.contarUsuariosActivosPorRol(nombreRol);
    }
}
