package com.ptec.cbanc.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.ptec.cbanc.dominio.entidades.Movimiento;

public interface IMovimientoRepositorio {

	Movimiento guardarMovimiento(Movimiento movimiento);

	Optional<Movimiento> buscarMovimientoPorId(Long idMovimiento);

	List<Movimiento> listarMovimientos();

	void eliminarMovimiento(Long idMovimiento);
}
