package com.ptec.cbanc.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.ptec.cbanc.dominio.entidades.Persona;
import com.ptec.cbanc.infraestructura.persistencia.jpa.PersonaJpa;

@Mapper(componentModel = "spring")
public interface IPersonaJpaMapper {

	Persona toDomain(PersonaJpa entity);

	PersonaJpa toEntity(Persona persona);
}
