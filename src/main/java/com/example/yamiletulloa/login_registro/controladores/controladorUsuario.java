package com.example.yamiletulloa.login_registro.controladores;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.yamiletulloa.login_registro.servicios.servicioUsuario;
import com.example.yamiletulloa.login_registro.modelos.LoginUsuario;
import com.example.yamiletulloa.login_registro.modelos.Usuario;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller

public class controladorUsuario {
     @Autowired
    private servicioUsuario servicioUsuario;
    
    // Mostrar página de registro y login
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("nuevoUsuario", new Usuario());
        model.addAttribute("loginUsuario", new LoginUsuario());
        return "index";
    }
    
    // Procesar registro
    @PostMapping("/procesa/registro")
    public String procesarRegistro(
            @Valid @ModelAttribute("nuevoUsuario") Usuario nuevoUsuario,
            BindingResult resultado,
            Model model,
            HttpSession session) {
        
        // Registrar usuario
        Usuario usuario = servicioUsuario.registrarUsuario(nuevoUsuario, resultado);
        
        // Si hay errores, volver a mostrar el formulario
        if (resultado.hasErrors()) {
            model.addAttribute("loginUsuario", new LoginUsuario());
            return "index";
        }
        
        // Guardar el ID del usuario en sesión
        session.setAttribute("usuarioId", usuario.getId());
        
        // Redirigir a la página de inicio
        return "redirect:/inicio";
    }
    
    // Procesar login
    @PostMapping("/procesa/login")
    public String procesarLogin(
            @Valid @ModelAttribute("loginUsuario") LoginUsuario loginUsuario,
            BindingResult resultado,
            Model model,
            HttpSession session) {
        
        // Login de usuario
        Usuario usuario = servicioUsuario.loginUsuario(loginUsuario, resultado);
        
        // Si hay errores, volver a mostrar el formulario
        if (resultado.hasErrors()) {
            model.addAttribute("nuevoUsuario", new Usuario());
            return "index";
        }
        
        // Guardar el ID del usuario en sesión
        session.setAttribute("usuarioId", usuario.getId());
        
        // Redirigir a la página de inicio
        return "redirect:/inicio";
    }
    
    // Mostrar página de inicio
    @GetMapping("/inicio")
    public String inicio(HttpSession session, Model model) {
        
        // Verificar que el usuario esté logueado
        Long usuarioId = (Long) session.getAttribute("usuarioId");
        
        if (usuarioId == null) {
            return "redirect:/";
        }
        
        // Buscar el usuario
        Usuario usuario = servicioUsuario.buscarUsuarioPorId(usuarioId);
        model.addAttribute("usuario", usuario);
        
        return "inicio";
    }
    
    // Cerrar sesión
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
