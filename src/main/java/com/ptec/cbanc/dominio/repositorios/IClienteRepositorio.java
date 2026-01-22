package com.ptec.cbanc.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.ptec.cbanc.dominio.entidades.Cliente;

public interface IClienteRepositorio {

	Cliente guardarCliente(Cliente cliente);

	Optional<Cliente> buscarClientePorId(Long idCliente);

	List<Cliente> listarClientes();

	void eliminarCliente(Long idCliente);
}
