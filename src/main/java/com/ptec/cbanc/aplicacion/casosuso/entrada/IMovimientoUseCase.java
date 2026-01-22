package com.ptec.cbanc.aplicacion.casosuso.entrada;

import java.util.List;

import com.ptec.cbanc.dominio.entidades.Movimiento;

public interface IMovimientoUseCase {

	Movimiento guardarMovimiento(Movimiento movimiento);

	Movimiento buscarMovimientoPorId(Long idMovimiento);

	List<Movimiento> listarMovimientos();

	void eliminarMovimiento(Long idMovimiento);
}
