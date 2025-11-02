package com.example.yamiletulloa.login_registro.servicios;

import java.util.Optional;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.validation.BindingResult;


import com.example.yamiletulloa.login_registro.modelos.LoginUsuario;
import com.example.yamiletulloa.login_registro.modelos.Usuario;
import com.example.yamiletulloa.login_registro.repositorios.repositorioUsuario;

@Service
    public class servicioUsuario {
 @Autowired
    private repositorioUsuario repositorioUsuario;
    
    // Registrar usuario
    public Usuario registrarUsuario(Usuario usuario, BindingResult resultado) {
        
        // Validar que el nombre de usuario no esté duplicado
        if (repositorioUsuario.existsByNombreUsuario(usuario.getNombreUsuario())) {
            resultado.rejectValue("nombreUsuario", "Duplicado", "El nombre de usuario ya existe");
        }
        
        // Validar que las contraseñas coincidan
        if (!usuario.getContraseña().equals(usuario.getConfirmacionContraseña())) {
            resultado.rejectValue("confirmacionContraseña", "Coincidencia", "Las contraseñas no coinciden");
        }
        
        // Si hay errores, retornar null
        if (resultado.hasErrors()) {
            return null;
        }
        
        // Encriptar la contraseña
        String contraseñaEncriptada = BCrypt.hashpw(usuario.getContraseña(), BCrypt.gensalt());
        usuario.setContraseña(contraseñaEncriptada);
        
        // Guardar el usuario
        return repositorioUsuario.save(usuario);
    }
    
    // Login de usuario
    public Usuario loginUsuario(LoginUsuario loginUsuario, BindingResult resultado) {
        
        // Si hay errores de validación básicos, retornar null
        if (resultado.hasErrors()) {
            return null;
        }
        
        // Buscar el usuario por nombre de usuario
        Optional<Usuario> usuarioOpt = repositorioUsuario.findByNombreUsuario(loginUsuario.getNombreUsuario());
        
        // Si el usuario no existe
        if (!usuarioOpt.isPresent()) {
            resultado.rejectValue("contraseña", "Login", "Credenciales inválidas");
            return null;
        }
        
        Usuario usuario = usuarioOpt.get();
        
        // Verificar la contraseña
        if (!BCrypt.checkpw(loginUsuario.getContraseña(), usuario.getContraseña())) {
            resultado.rejectValue("contraseña", "Login", "Credenciales inválidas");
            return null;
        }
        
        return usuario;
    }
    
   // Buscar usuario por ID
public Usuario buscarUsuarioPorId(Long id) {
    Optional<Usuario> usuarioOpt = repositorioUsuario.findById(id);
    return usuarioOpt.orElse(null);
}
    }

