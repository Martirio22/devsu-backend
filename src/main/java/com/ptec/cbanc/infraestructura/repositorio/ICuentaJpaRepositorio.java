package com.ptec.cbanc.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ptec.cbanc.infraestructura.persistencia.jpa.CuentaJpa;

public interface ICuentaJpaRepositorio extends JpaRepository<CuentaJpa, Long> {

}
