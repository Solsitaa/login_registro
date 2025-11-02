package com.example.yamiletulloa.login_registro.repositorios;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.yamiletulloa.login_registro.modelos.Usuario;

@Repository
public interface repositorioUsuario extends CrudRepository<Usuario, Long> {
    
    Optional<Usuario> findByNombreUsuario(String nombreUsuario);
    
    boolean existsByNombreUsuario(String nombreUsuario);
}
