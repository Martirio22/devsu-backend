package com.ptec.cbanc.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "Cliente")
@Data
public class ClienteJpa extends PersonaJpa implements Serializable {

	private static final long serialVersionUID = 1L;

	@Column(unique = true, nullable = false)
    private String clienteId;

    private String contrasena;
    private boolean estado;

}
