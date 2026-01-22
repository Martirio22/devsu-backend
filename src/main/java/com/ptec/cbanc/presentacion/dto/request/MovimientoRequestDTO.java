package com.ptec.cbanc.presentacion.dto.request;

import java.time.LocalDateTime;
import java.util.Date;

import com.ptec.cbanc.dominio.entidades.Cuenta;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MovimientoRequestDTO {

	private Long idMovimiento;
    @NotNull
    private LocalDateTime fecha;
    @NotBlank
    private String tipoMovimiento;
    @NotNull
    private double valor;
    @NotNull
    private double saldo;
    @NotNull
    private Long idCuenta;
}
