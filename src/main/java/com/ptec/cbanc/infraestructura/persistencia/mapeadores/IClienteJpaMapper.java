package com.ptec.cbanc.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.ptec.cbanc.dominio.entidades.Cliente;
import com.ptec.cbanc.infraestructura.persistencia.jpa.ClienteJpa;

@Mapper(componentModel = "spring")
public interface IClienteJpaMapper {

	Cliente toDomain(ClienteJpa entity);

	ClienteJpa toEntity(Cliente cliente);
}
