package com.ptec.cbanc.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ptec.cbanc.infraestructura.persistencia.jpa.PersonaJpa;

public interface IPersonaJpaRepositorio extends JpaRepository<PersonaJpa, Long> {

}
