package com.ptec.cbanc.presentacion.mapeador;

import org.mapstruct.Mapper;

import com.ptec.cbanc.dominio.entidades.Persona;
import com.ptec.cbanc.presentacion.dto.request.PersonaRequestDTO;
import com.ptec.cbanc.presentacion.dto.response.PersonaResponseDTO;

@Mapper(componentModel = "spring")
public interface IPersonaDTOMapper {

	Persona toDomain(PersonaRequestDTO entity);

	PersonaResponseDTO toResponseDTO(Persona persona);
}
