package com.ptec.cbanc.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ptec.cbanc.infraestructura.persistencia.jpa.ClienteJpa;

public interface IClienteJpaRepositorio extends JpaRepository<ClienteJpa, Long> {

}
