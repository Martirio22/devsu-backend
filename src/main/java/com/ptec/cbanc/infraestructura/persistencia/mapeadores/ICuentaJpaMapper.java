package com.ptec.cbanc.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.ptec.cbanc.dominio.entidades.Cuenta;
import com.ptec.cbanc.infraestructura.persistencia.jpa.CuentaJpa;

@Mapper(componentModel = "spring")
public interface ICuentaJpaMapper {

	Cuenta toDomain(CuentaJpa entity);

	CuentaJpa toEntity(Cuenta cuenta);
}
