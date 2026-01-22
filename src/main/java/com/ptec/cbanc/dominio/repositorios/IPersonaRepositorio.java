package com.ptec.cbanc.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.ptec.cbanc.dominio.entidades.Persona;

public interface IPersonaRepositorio {

	Persona guardarPersona(Persona persona);

	Optional<Persona> buscarPersonaPorId(Long idPersona);

	List<Persona> listarPersonas();

	void eliminarPersona(Long idPersona);
}
