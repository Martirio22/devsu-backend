package com.ptec.cbanc.presentacion.mapeador;

import org.mapstruct.Mapper;

import com.ptec.cbanc.dominio.entidades.Cliente;
import com.ptec.cbanc.presentacion.dto.request.ClienteRequestDTO;
import com.ptec.cbanc.presentacion.dto.response.ClienteResponseDTO;

@Mapper(componentModel = "spring")
public interface IClienteDTOMapper {

	Cliente toDomain(ClienteRequestDTO entity);

	ClienteResponseDTO toResponseDTO(Cliente cliente);
}
