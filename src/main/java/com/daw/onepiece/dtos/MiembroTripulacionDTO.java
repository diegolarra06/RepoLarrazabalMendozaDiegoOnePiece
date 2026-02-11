package com.daw.onepiece.dtos;

public class MiembroTripulacionDTO {

	private Integer id;
	private String nombre;
	private String rol;
	private String frutaDiablo;

	public MiembroTripulacionDTO() {
	}

	public MiembroTripulacionDTO(Integer id, String nombre, String rol, String frutaDiablo) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.rol = rol;
		this.frutaDiablo = frutaDiablo;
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

	public String getRol() {
		return rol;
	}

	public void setRol(String rol) {
		this.rol = rol;
	}

	public String getFrutaDiablo() {
		return frutaDiablo;
	}

	public void setFrutaDiablo(String frutaDiablo) {
		this.frutaDiablo = frutaDiablo;
	}
}
