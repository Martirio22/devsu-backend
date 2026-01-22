package com.ptec.cbanc.dominio.entidades;

import java.io.Serializable;

public class Persona implements Serializable {

	private static final long serialVersionUID = 1L;

	private final Long idPersona;
	private final String nombre;
	private final String genero;
	private final int edad;
	private final String identificacion;
	private final String direccion;
	private final String telefono;
	
	public Persona(Long idPersona, String nombre, String genero, int edad, String identificacion, String direccion,
			String telefono) {
		super();
		this.idPersona = idPersona;
		this.nombre = nombre;
		this.genero = genero;
		this.edad = edad;
		this.identificacion = identificacion;
		this.direccion = direccion;
		this.telefono = telefono;
	}

	public Long getIdPersona() {
		return idPersona;
	}

	public String getNombre() {
		return nombre;
	}

	public String getGenero() {
		return genero;
	}

	public int getEdad() {
		return edad;
	}

	public String getIdentificacion() {
		return identificacion;
	}

	public String getDireccion() {
		return direccion;
	}

	public String getTelefono() {
		return telefono;
	}
	
	
}
