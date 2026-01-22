package com.ptec.cbanc.aplicacion.casosuso.impl;

import java.util.List;

import com.ptec.cbanc.aplicacion.casosuso.entrada.ICuentaUseCase;
import com.ptec.cbanc.dominio.entidades.Cuenta;
import com.ptec.cbanc.dominio.repositorios.ICuentaRepositorio;

public class CuentaUseCaseImpl implements ICuentaUseCase {

	private final ICuentaRepositorio repositorio;

	public CuentaUseCaseImpl(ICuentaRepositorio repositorio) {
		super();
		this.repositorio = repositorio;
	}

	@Override
	public Cuenta guardarCuenta(Cuenta cuenta) {
		return repositorio.guardarCuenta(cuenta);
	}

	@Override
	public Cuenta buscarCuentaPorId(Long idCuenta) {
		return repositorio.buscarCuentaPorId(idCuenta).orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));
	}

	@Override
	public List<Cuenta> listarCuentas() {
		return repositorio.listarCuentas();
	}

	@Override
	public void eliminarCuenta(Long idCuenta) {
		repositorio.eliminarCuenta(idCuenta);
	}
	
	
}
