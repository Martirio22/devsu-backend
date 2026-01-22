package com.ptec.cbanc.aplicacion.casosuso.entrada;

import java.util.List;

import com.ptec.cbanc.dominio.entidades.Cuenta;

public interface ICuentaUseCase {

	Cuenta guardarCuenta(Cuenta cuenta);

	Cuenta buscarCuentaPorId(Long idCuenta);

	List<Cuenta> listarCuentas();

	void eliminarCuenta(Long idCuenta);
}
