package com.opiweb.app.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioFormDTO {
    @NotBlank(message = "El nombre no puede estar vacío")
    private String username;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;

    @NotBlank(message = "El primer apellido no puede estar vacío")
    private String primerApellido;

    @NotBlank(message = "El segundo apellido no puede estar vacío")
    private String segundoApellido;

    @NotBlank(message = "El DNI no puede estar vacío")
    @Size(min = 9, max = 9, message = "El DNI debe tener 9 caracteres")
    private String dni;

    @NotNull(message = "La fecha de nacimiento no puede estar vacía")
    private LocalDate fecha_nacimiento;

    @NotBlank(message = "El email no puede estar vacío")
    @Email(message = "El email debe tener un formato válido")
    private String email;

    @NotBlank(message = "La contraseña no puede estar vacía")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String password;

    @NotNull(message = "Debe seleccionar una provincia")
    private Long provinciaId;

    @AssertTrue(message = "Debe aceptar las condiciones para continuar")
    private boolean condiciones;
}