package com.opiweb.app.exceptions;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(AccessDeniedException.class)
    public String handleAccesoDenegado(AccessDeniedException ex, Model model) {
        model.addAttribute("mensajeError", "No tienes permiso para acceder a esta página.");
        return "error/403";
    }

    @ExceptionHandler(UsuarioNotFoundException.class)
    public String handleUsuarioNoEncontrado(UsuarioNotFoundException ex, Model model) {
        model.addAttribute("mensajeError", ex.getMessage());
        return "error/404";
    }

    @ExceptionHandler(VotoDuplicadoException.class)
    public String handleAccesoDenegado(VotoDuplicadoException ex, Model model) {
        model.addAttribute("mensajeError", ex.getMessage());
        return "error/500";
    }

    @ExceptionHandler(Exception.class)
    public String handleErrorGeneral(Exception ex, Model model) {
        model.addAttribute("mensajeError", "Ha ocurrido un error inesperado.");
        return "error/500";
    }

}