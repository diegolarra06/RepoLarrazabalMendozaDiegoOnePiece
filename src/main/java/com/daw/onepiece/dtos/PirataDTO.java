package com.daw.onepiece.dtos;

import java.time.LocalDate;

public class PirataDTO {

	private Integer id;
	private String nombre;
	private String frutaDiablo;
	private LocalDate fechaNacimiento;
	private String isla; 
	private Integer idIsla; 
	private Integer activo;
	private String tripulacion; 

	public PirataDTO() {
	}

	public PirataDTO(Integer id, String nombre, String frutaDiablo, LocalDate fechaNacimiento, String isla,
			Integer idIsla, Integer activo, String tripulacion) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.frutaDiablo = frutaDiablo;
		this.fechaNacimiento = fechaNacimiento;
		this.isla = isla;
		this.idIsla = idIsla;
		this.activo = activo;
		this.tripulacion = tripulacion;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getFrutaDiablo() {
		return frutaDiablo;
	}

	public void setFrutaDiablo(String frutaDiablo) {
		this.frutaDiablo = frutaDiablo;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public String getIsla() {
		return isla;
	}

	public void setIsla(String isla) {
		this.isla = isla;
	}

	public Integer getIdIsla() {
		return idIsla;
	}

	public void setIdIsla(Integer idIsla) {
		this.idIsla = idIsla;
	}

	public Integer getActivo() {
		return activo;
	}

	public void setActivo(Integer activo) {
		this.activo = activo;
	}

	public String getTripulacion() {
		return tripulacion;
	}

	public void setTripulacion(String tripulacion) {
		this.tripulacion = tripulacion;
	}
}
