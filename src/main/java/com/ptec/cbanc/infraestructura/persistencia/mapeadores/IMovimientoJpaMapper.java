package com.ptec.cbanc.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.ptec.cbanc.dominio.entidades.Movimiento;
import com.ptec.cbanc.infraestructura.persistencia.jpa.MovimientoJpa;

@Mapper(componentModel = "spring")
public interface IMovimientoJpaMapper {

	Movimiento toDomain(MovimientoJpa entity);

	MovimientoJpa toEntity(Movimiento movimiento);
}
