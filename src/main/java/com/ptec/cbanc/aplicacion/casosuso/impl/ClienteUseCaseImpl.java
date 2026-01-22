package com.ptec.cbanc.aplicacion.casosuso.impl;

import java.util.List;

import com.ptec.cbanc.aplicacion.casosuso.entrada.IClienteUseCase;
import com.ptec.cbanc.dominio.entidades.Cliente;
import com.ptec.cbanc.dominio.repositorios.IClienteRepositorio;

public class ClienteUseCaseImpl implements IClienteUseCase {

	private final IClienteRepositorio repositorio;

	public ClienteUseCaseImpl(IClienteRepositorio repositorio) {
		super();
		this.repositorio = repositorio;
	}

	@Override
	public Cliente guardarCliente(Cliente cliente) {
		return repositorio.guardarCliente(cliente);
	}

	@Override
	public Cliente buscarClientePorId(Long idCliente) {
		return repositorio.buscarClientePorId(idCliente).orElseThrow(() -> new RuntimeException("Cliente no encontardo"));
	}

	@Override
	public List<Cliente> listarClientes() {
		return repositorio.listarClientes();
	}

	@Override
	public void eliminarCliente(Long idCliente) {
		repositorio.eliminarCliente(idCliente);
	}
}
