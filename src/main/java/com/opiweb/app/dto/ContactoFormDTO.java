package com.opiweb.app.dto;


import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ContactoFormDTO {
    
 @NotBlank(message = "El nombre no puede estar vacío o en blanco")
    private String nombre;

    @Email
    @NotBlank(message = "El email no puede estar vacío o en blanco")
    private String email;

    @NotNull(message = "Debe seleccionar un tipo")
    private String tipo;

    @NotBlank(message = "Debe rellenar el motivo de la consulta")
    private String comentarios;

    @AssertTrue(message = "Debe aceptar las condiciones para continuar")
    private boolean condiciones;


    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getComentarios() {
        return this.comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    public boolean isCondiciones() {
        return this.condiciones;
    }

    public boolean getCondiciones() {
        return this.condiciones;
    }

    public void setCondiciones(boolean condiciones) {
        this.condiciones = condiciones;
    }

}