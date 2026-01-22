package com.ptec.cbanc.aplicacion.casosuso.entrada;

import java.util.List;

import com.ptec.cbanc.dominio.entidades.Cliente;

public interface IClienteUseCase {

	Cliente guardarCliente(Cliente cliente);

	Cliente buscarClientePorId(Long idCliente);

	List<Cliente> listarClientes();

	void eliminarCliente(Long idCliente);
}
