package com.ptec.cbanc.dominio.entidades;

import java.io.Serializable;

public class Cuenta implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private final Long idCuenta;
    private final Long numeroCuenta;
    private final String tipoCuenta;
    private final double saldoInicial;
    private final boolean estado;
    private final Long idPersonaCliente;
	public Cuenta(Long idCuenta, Long numeroCuenta, String tipoCuenta, double saldoInicial, boolean estado,
			Long idPersonaCliente) {
		super();
		this.idCuenta = idCuenta;
		this.numeroCuenta = numeroCuenta;
		this.tipoCuenta = tipoCuenta;
		this.saldoInicial = saldoInicial;
		this.estado = estado;
		this.idPersonaCliente = idPersonaCliente;
	}
	public Long getIdCuenta() {
		return idCuenta;
	}
	public Long getNumeroCuenta() {
		return numeroCuenta;
	}
	public String getTipoCuenta() {
		return tipoCuenta;
	}
	public double getSaldoInicial() {
		return saldoInicial;
	}
	public boolean isEstado() {
		return estado;
	}
	public Long getIdPersonaCliente() {
		return idPersonaCliente;
	}
	
	
}
