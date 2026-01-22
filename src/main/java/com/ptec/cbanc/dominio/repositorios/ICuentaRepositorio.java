package com.ptec.cbanc.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.ptec.cbanc.dominio.entidades.Cuenta;

public interface ICuentaRepositorio {

	Cuenta guardarCuenta(Cuenta cuenta);

	Optional<Cuenta> buscarCuentaPorId(Long idCuenta);

	List<Cuenta> listarCuentas();

	void eliminarCuenta(Long idCuenta);
}
