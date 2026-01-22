package com.ptec.cbanc.presentacion.dto.request;

import com.ptec.cbanc.dominio.entidades.Cliente;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CuentaRequestDTO {

	private Long idCuenta;
    @NotNull
    private Long numeroCuenta;
    @NotBlank
    private String tipoCuenta;
    @NotNull
    private double saldoInicial;
    @NotNull
    private boolean estado;
    @NotNull
    private Long idPersonaCliente;
}
