package com.ptec.cbanc.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.ptec.cbanc.dominio.entidades.Cliente;
import com.ptec.cbanc.dominio.repositorios.IClienteRepositorio;
import com.ptec.cbanc.infraestructura.persistencia.jpa.ClienteJpa;
import com.ptec.cbanc.infraestructura.persistencia.mapeadores.IClienteJpaMapper;
import com.ptec.cbanc.infraestructura.repositorio.IClienteJpaRepositorio;

public class ClienteRepositorioImpl implements IClienteRepositorio {

	private final IClienteJpaRepositorio jpaRepository;
	private final IClienteJpaMapper entityMapper;
	
	public ClienteRepositorioImpl(IClienteJpaRepositorio jpaRepository, IClienteJpaMapper entityMapper) {
		super();
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}
	
	@Override
	public Cliente guardarCliente(Cliente cliente) {
		ClienteJpa entity = entityMapper.toEntity(cliente);
		ClienteJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Cliente> buscarClientePorId(Long idCliente) {
		return jpaRepository.findById(idCliente).map(entityMapper::toDomain);
	}

	@Override
	public List<Cliente> listarClientes() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminarCliente(Long idCliente) {
		jpaRepository.deleteById(idCliente);
	}

}
