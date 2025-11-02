<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login y Registro</title>
    </head>
<body>
    <div class="main-container">
        <div class="header">
            <h1>🔐 Sistema de Autenticación</h1>
            <p>Crea una cuenta nueva o inicia sesión con tus credenciales</p>
        </div>
        
        <div class="forms-wrapper">
            <!-- Formulario de Registro -->
            <div class="form-container">
                <h2>📝 Registro</h2>
                <form:form action="/procesa/registro" method="post" modelAttribute="nuevoUsuario">
                    <div class="form-group">
                        <label>Nombre de Usuario</label>
                        <form:input path="nombreUsuario" placeholder="Ej: usuario123" class="${not empty errors and errors.hasFieldErrors('nombreUsuario') ? 'error-input' : ''}"/>
                        <form:errors path="nombreUsuario" cssClass="error"/>
                    </div>
                    
                    <div class="form-group">
                        <label>Contraseña</label>
                        <form:password path="contraseña" placeholder="Mínimo 8 caracteres" class="${not empty errors and errors.hasFieldErrors('contraseña') ? 'error-input' : ''}"/>
                        <form:errors path="contraseña" cssClass="error"/>
                    </div>
                    
                    <div class="form-group">
                        <label>Confirmar Contraseña</label>
                        <form:password path="confirmacionContraseña" placeholder="Repite tu contraseña" class="${not empty errors and errors.hasFieldErrors('confirmacionContraseña') ? 'error-input' : ''}"/>
                        <form:errors path="confirmacionContraseña" cssClass="error"/>
                    </div>
                    
                    <div class="form-group">
                        <label>Correo Electrónico</label>
                        <form:input path="correo" type="email" placeholder="usuario@ejemplo.com" class="${not empty errors and errors.hasFieldErrors('correo') ? 'error-input' : ''}"/>
                        <form:errors path="correo" cssClass="error"/>
                    </div>
                    
                    <div class="form-group">
                        <label>Nombre</label>
                        <form:input path="nombre" placeholder="Tu nombre" class="${not empty errors and errors.hasFieldErrors('nombre') ? 'error-input' : ''}"/>
                        <form:errors path="nombre" cssClass="error"/>
                    </div>
                    
                    <div class="form-group">
                        <label>Apellido</label>
                        <form:input path="apellido" placeholder="Tu apellido" class="${not empty errors and errors.hasFieldErrors('apellido') ? 'error-input' : ''}"/>
                        <form:errors path="apellido" cssClass="error"/>
                    </div>
                    
                    <div class="form-group">
                        <label>Fecha de Nacimiento</label>
                        <form:input path="fechaDeNacimiento" type="date" class="${not empty errors and errors.hasFieldErrors('fechaDeNacimiento') ? 'error-input' : ''}"/>
                        <form:errors path="fechaDeNacimiento" cssClass="error"/>
                    </div>
                    
                    <button type="submit">Crear Cuenta</button>
                </form:form>
            </div>
            
            <!-- Formulario de Login -->
            <div class="form-container">
                <h2>🔑 Iniciar Sesión</h2>
                <form:form action="/procesa/login" method="post" modelAttribute="loginUsuario">
                    <div class="form-group">
                        <label>Nombre de Usuario</label>
                        <form:input path="nombreUsuario" placeholder="Tu nombre de usuario" class="${not empty errors and errors.hasFieldErrors('nombreUsuario') ? 'error-input' : ''}"/>
                        <form:errors path="nombreUsuario" cssClass="error"/>
                    </div>
                    
                    <div class="form-group">
                        <label>Contraseña</label>
                        <form:password path="contraseña" placeholder="Tu contraseña" class="${not empty errors and errors.hasFieldErrors('contraseña') ? 'error-input' : ''}"/>
                        <form:errors path="contraseña" cssClass="error"/>
                    </div>
                    
                    <button type="submit">Entrar</button>
                </form:form>
                
                <div class="form-divider">
                    <span>¿Primera vez aquí?</span>
                </div>
                
                <p style="text-align: center; color: #666; font-size: 14px;">
                    Crea una cuenta en el formulario de registro →
                </p>
            </div>
        </div>
    </div>
</body>
</html>