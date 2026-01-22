package com.ptec.cbanc.presentacion.mapeador;

import org.mapstruct.Mapper;

import com.ptec.cbanc.dominio.entidades.Cuenta;
import com.ptec.cbanc.presentacion.dto.request.CuentaRequestDTO;
import com.ptec.cbanc.presentacion.dto.response.CuentaResponseDTO;

@Mapper(componentModel = "spring")
public interface ICuentaDTOMapper {

	Cuenta toDomain(CuentaRequestDTO entity);

	CuentaResponseDTO toResponseDTO(Cuenta cuenta);
}
