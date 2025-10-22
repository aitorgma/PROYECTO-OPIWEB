package com.opiweb.app.dto;

import java.util.ArrayList;
import java.util.List;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class QuestionFormDTO {
    
    @NotBlank
    private String titulo;

    @NotBlank
    private String pregunta;

    @NotNull
    private Long categoriaId;

    @NotEmpty
    private List<String> opciones = new ArrayList<>();
}

