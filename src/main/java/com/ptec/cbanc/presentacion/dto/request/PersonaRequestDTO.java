package com.ptec.cbanc.presentacion.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PersonaRequestDTO {

	private Long idPersona;
	@NotBlank
	private String nombre;
	@NotBlank
	private String genero;
	private int edad;
	@NotBlank
	private String identificacion;
	@NotBlank
	private String direccion;
	@NotBlank
	private String telefono;
}
