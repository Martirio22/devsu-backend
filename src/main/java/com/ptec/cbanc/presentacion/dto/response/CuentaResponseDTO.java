package com.ptec.cbanc.presentacion.dto.response;

import com.ptec.cbanc.presentacion.dto.request.ClienteRequestDTO;

import lombok.Data;

@Data
public class CuentaResponseDTO {

	private Long idCuenta;
    private Long numeroCuenta;
    private String tipoCuenta;
    private double saldoInicial;
    private boolean estado;

    private Long idPersonaCliente;
}
