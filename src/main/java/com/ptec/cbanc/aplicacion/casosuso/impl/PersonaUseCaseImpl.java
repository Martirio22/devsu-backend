package com.ptec.cbanc.aplicacion.casosuso.impl;

import java.util.List;

import com.ptec.cbanc.aplicacion.casosuso.entrada.IPersonaUseCase;
import com.ptec.cbanc.dominio.entidades.Persona;
import com.ptec.cbanc.dominio.repositorios.IPersonaRepositorio;

public class PersonaUseCaseImpl implements IPersonaUseCase {

	private final IPersonaRepositorio repositorio;

	public PersonaUseCaseImpl(IPersonaRepositorio repositorio) {
		super();
		this.repositorio = repositorio;
	}

	@Override
	public Persona guardarPersona(Persona persona) {
		return repositorio.guardarPersona(persona);
	}

	@Override
	public Persona buscarPerosnaPorId(Long idPersona) {
		return repositorio.buscarPersonaPorId(idPersona).orElseThrow(() -> new RuntimeException("Persona no encontrada"));
	}

	@Override
	public List<Persona> listarPersonas() {
		return repositorio.listarPersonas();
	}

	@Override
	public void eliminarPersona(Long idPersona) {
		repositorio.eliminarPersona(idPersona);
	}
	
	
}
