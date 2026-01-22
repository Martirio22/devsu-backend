package com.ptec.cbanc.aplicacion.casosuso.impl;

import java.util.List;

import com.ptec.cbanc.aplicacion.casosuso.entrada.IMovimientoUseCase;
import com.ptec.cbanc.dominio.entidades.Movimiento;
import com.ptec.cbanc.dominio.repositorios.IMovimientoRepositorio;

public class MovimientoUseCaseImpl implements IMovimientoUseCase {

	private final IMovimientoRepositorio repositorio;

	public MovimientoUseCaseImpl(IMovimientoRepositorio repositorio) {
		super();
		this.repositorio = repositorio;
	}

	@Override
	public Movimiento guardarMovimiento(Movimiento movimiento) {
		return repositorio.guardarMovimiento(movimiento);
	}

	@Override
	public Movimiento buscarMovimientoPorId(Long idMovimiento) {
		return repositorio.buscarMovimientoPorId(idMovimiento).orElseThrow(() -> new RuntimeException("Movimiento no encontrado"));
	}

	@Override
	public List<Movimiento> listarMovimientos() {
		return repositorio.listarMovimientos();
	}

	@Override
	public void eliminarMovimiento(Long idMovimiento) {
		repositorio.eliminarMovimiento(idMovimiento);
	}
}
