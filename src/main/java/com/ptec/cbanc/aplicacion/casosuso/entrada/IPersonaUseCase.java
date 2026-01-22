package com.ptec.cbanc.aplicacion.casosuso.entrada;

import java.util.List;

import com.ptec.cbanc.dominio.entidades.Persona;

public interface IPersonaUseCase {

	Persona guardarPersona(Persona persona);

	Persona buscarPerosnaPorId(Long idPersona);

	List<Persona> listarPersonas();

	void eliminarPersona(Long idPersona);
}
