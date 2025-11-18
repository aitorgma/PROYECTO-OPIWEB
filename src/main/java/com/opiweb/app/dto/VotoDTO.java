package com.opiweb.app.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VotoDTO {

    @NotNull(message = "Debe seleccionar una pregunta")
    private Long questionId;

    @NotNull(message = "Debe seleccionar una opción")
    private Long opcionId;

    public VotoDTO() {
    }

    public VotoDTO(Long questionId, Long opcionId) {
        this.questionId = questionId;
        this.opcionId = opcionId;
    }

}
