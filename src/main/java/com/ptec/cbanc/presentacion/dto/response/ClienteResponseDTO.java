package com.ptec.cbanc.presentacion.dto.response;


import lombok.Data;

@Data
public class ClienteResponseDTO {

    private Long idPersona;

    // Persona
    private String nombre;
    private String genero;
    private int edad;
    private String identificacion;
    private String direccion;
    private String telefono;

    // Cliente
    private String clienteId;
    private String contrasena;
    private boolean estado;
}
