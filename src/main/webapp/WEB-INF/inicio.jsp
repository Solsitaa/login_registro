<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Inicio</title>
    </head>
<body>
    <div class="welcome-container">
        <h1>Bienvenid@ de vuelta a la aplicación de Login y Registro</h1>
        
        <c:if test="${not empty usuario}">
            <div class="user-info">
                <p><strong>Usuario:</strong> ${usuario.nombreUsuario}</p>
                <p><strong>Nombre completo:</strong> ${usuario.nombre} ${usuario.apellido}</p>
                <p><strong>Correo:</strong> ${usuario.correo}</p>
                <p><strong>Fecha de Nacimiento:</strong> ${usuario.fechaDeNacimiento}</p>
            </div>
        </c:if>
        
        <a href="/logout" class="logout-btn">Cerrar Sesión</a>
    </div>
</body>
</html>