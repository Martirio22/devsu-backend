package com.ptec.cbanc.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.ptec.cbanc.dominio.entidades.Persona;
import com.ptec.cbanc.dominio.repositorios.IPersonaRepositorio;
import com.ptec.cbanc.infraestructura.persistencia.jpa.PersonaJpa;
import com.ptec.cbanc.infraestructura.persistencia.mapeadores.IPersonaJpaMapper;
import com.ptec.cbanc.infraestructura.repositorio.IPersonaJpaRepositorio;

public class PersonaRepositorioImpl implements IPersonaRepositorio {

	private final IPersonaJpaRepositorio jpaRepository;
	private final IPersonaJpaMapper entityMapper;
	
	public PersonaRepositorioImpl(IPersonaJpaRepositorio jpaRepository, IPersonaJpaMapper entityMapper) {
		super();
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public Persona guardarPersona(Persona persona) {
		PersonaJpa entity = entityMapper.toEntity(persona);
		PersonaJpa guardado = jpaRepository.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<Persona> buscarPersonaPorId(Long idPersona) {
		return jpaRepository.findById(idPersona).map(entityMapper::toDomain);
	}

	@Override
	public List<Persona> listarPersonas() {
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminarPersona(Long idPersona) {
		jpaRepository.deleteById(idPersona);
	}
	
}
