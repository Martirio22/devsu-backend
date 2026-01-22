package com.ptec.cbanc.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ptec.cbanc.infraestructura.persistencia.jpa.MovimientoJpa;

public interface IMovimientoJpaRepositorio extends JpaRepository<MovimientoJpa, Long> {

}
