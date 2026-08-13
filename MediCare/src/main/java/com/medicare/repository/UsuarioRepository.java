package com.medicare.repository;

import com.medicare.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Consulta derivada: usada por Spring Security para autenticar
    Optional<Usuario> findByEmail(String email);

    // Consulta derivada: usuarios segun el nombre de su rol asignado
    List<Usuario> findByRol_Nombre(String nombreRol);

    // Consulta personalizada @Query: cuenta cuantos usuarios activos existen por rol
    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.rol.nombre = :nombreRol AND u.activo = true")
    Long contarUsuariosActivosPorRol(@Param("nombreRol") String nombreRol);

    // Consulta personalizada @Query: usuarios activos ordenados por nombre
    @Query("SELECT u FROM Usuario u WHERE u.activo = true ORDER BY u.nombre ASC")
    List<Usuario> listarUsuariosActivos();
}
