package com.ptec.cbanc.dominio.entidades;

import java.io.Serializable;

public class Cliente extends Persona implements Serializable {

	private static final long serialVersionUID = 1L;

	private final String clienteId;
    private final String contrasena;
    private final boolean estado;
	public Cliente(Long idPersona, String nombre, String genero, int edad, String identificacion, String direccion,
			String telefono, String clienteId, String contrasena, boolean estado) {
		super(idPersona, nombre, genero, edad, identificacion, direccion, telefono);
		this.clienteId = clienteId;
		this.contrasena = contrasena;
		this.estado = estado;
	}
	public String getClienteId() {
		return clienteId;
	}
	public String getContrasena() {
		return contrasena;
	}
	public boolean isEstado() {
		return estado;
	}
	
}
