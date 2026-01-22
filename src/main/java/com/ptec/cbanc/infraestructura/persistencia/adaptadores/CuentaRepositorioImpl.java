package com.ptec.cbanc.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.ptec.cbanc.dominio.entidades.Cuenta;
import com.ptec.cbanc.dominio.repositorios.ICuentaRepositorio;
import com.ptec.cbanc.infraestructura.persistencia.jpa.ClienteJpa;
import com.ptec.cbanc.infraestructura.persistencia.jpa.CuentaJpa;
import com.ptec.cbanc.infraestructura.persistencia.mapeadores.ICuentaJpaMapper;
import com.ptec.cbanc.infraestructura.repositorio.IClienteJpaRepositorio;
import com.ptec.cbanc.infraestructura.repositorio.ICuentaJpaRepositorio;

public class CuentaRepositorioImpl implements ICuentaRepositorio {
	
	private final ICuentaJpaRepositorio cuentaJpaRepository;
    private final IClienteJpaRepositorio clienteJpaRepository;
    private final ICuentaJpaMapper mapper;
	


	public CuentaRepositorioImpl(ICuentaJpaRepositorio cuentaJpaRepository, IClienteJpaRepositorio clienteJpaRepository,
			ICuentaJpaMapper mapper) {
		super();
		this.cuentaJpaRepository = cuentaJpaRepository;
		this.clienteJpaRepository = clienteJpaRepository;
		this.mapper = mapper;
	}

	@Override
	public Cuenta guardarCuenta(Cuenta cuenta) {

	    CuentaJpa entity = mapper.toEntity(cuenta);

	    Long idPersonaCliente = cuenta.getIdPersonaCliente(); // 👈 esto debe existir
	    ClienteJpa cliente = clienteJpaRepository.findById(idPersonaCliente)
	            .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

	    entity.setCliente(cliente); // 🔥 CLAVE

	    CuentaJpa guardado = cuentaJpaRepository.save(entity);
	    return mapper.toDomain(guardado);
	}

	@Override
	public Optional<Cuenta> buscarCuentaPorId(Long idCuenta) {
		return cuentaJpaRepository.findById(idCuenta).map(mapper::toDomain);
	}

	@Override
	public List<Cuenta> listarCuentas() {
		return cuentaJpaRepository.findAll().stream().map(mapper::toDomain).toList();
	}

	@Override
	public void eliminarCuenta(Long idCuenta) {
		cuentaJpaRepository.deleteById(idCuenta);
	}

}
