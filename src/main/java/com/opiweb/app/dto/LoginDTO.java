package com.opiweb.app.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginDTO {
    	@NotBlank
	private String nombre;

	@NotBlank
	private String password;
}

