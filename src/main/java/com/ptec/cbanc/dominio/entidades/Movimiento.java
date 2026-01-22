package com.ptec.cbanc.dominio.entidades;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

public class Movimiento implements Serializable {

	private static final long serialVersionUID = 1L;

	private final Long idMovimiento;
	private final LocalDateTime fecha;
	private final String tipoMovimiento;
	private final double valor;
	private final double saldo;
	private final Long idCuenta;
	public Movimiento(Long idMovimiento, LocalDateTime fecha, String tipoMovimiento, double valor, double saldo,
			Long idCuenta) {
		super();
		this.idMovimiento = idMovimiento;
		this.fecha = fecha;
		this.tipoMovimiento = tipoMovimiento;
		this.valor = valor;
		this.saldo = saldo;
		this.idCuenta = idCuenta;
	}
	public Long getIdMovimiento() {
		return idMovimiento;
	}
	public LocalDateTime getFecha() {
		return fecha;
	}
	public String getTipoMovimiento() {
		return tipoMovimiento;
	}
	public double getValor() {
		return valor;
	}
	public double getSaldo() {
		return saldo;
	}
	public Long getIdCuenta() {
		return idCuenta;
	}

	
	
}
