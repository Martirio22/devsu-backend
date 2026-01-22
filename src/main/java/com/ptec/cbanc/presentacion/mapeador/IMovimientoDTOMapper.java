package com.ptec.cbanc.presentacion.mapeador;

import org.mapstruct.Mapper;

import com.ptec.cbanc.dominio.entidades.Movimiento;
import com.ptec.cbanc.presentacion.dto.request.MovimientoRequestDTO;
import com.ptec.cbanc.presentacion.dto.response.MovimientoResponseDTO;

@Mapper(componentModel = "spring")
public interface IMovimientoDTOMapper {

	Movimiento toDomain(MovimientoRequestDTO entity);

	MovimientoResponseDTO toResponseDTO(Movimiento movimiento);
}
