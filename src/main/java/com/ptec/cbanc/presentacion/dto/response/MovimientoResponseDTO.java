package com.ptec.cbanc.presentacion.dto.response;

import java.time.LocalDateTime;
import java.util.Date;

import com.ptec.cbanc.presentacion.dto.request.CuentaRequestDTO;

import lombok.Data;

@Data
public class MovimientoResponseDTO {

	private Long idMovimiento;
    private LocalDateTime fecha;
    private String tipoMovimiento;
    private double valor;
    private double saldo;

    private Long idCuenta;
}
