package com.ptec.cbanc.presentacion.dto.request;

import com.ptec.cbanc.dominio.entidades.Persona;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ClienteRequestDTO {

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
    @NotBlank
    private String clienteId;
    @NotBlank
    private String contrasena;
    private boolean estado;
}
