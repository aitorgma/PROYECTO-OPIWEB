package com.opiweb.app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CambioPasswordDTO {

    @NotBlank(message = "La contraseña actual no puede estar vacía")
    private String passwordActual;

    @NotBlank(message = "La nueva contraseña no puede estar vacía")
    @Size(min = 6, message = "La nueva contraseña debe tener al menos 6 caracteres")
    private String nuevaPassword;

    @NotBlank(message = "Debe confirmar la nueva contraseña")
    private String confirmarPassword;
}