package com.daw.onepiece.entities;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "`isla`")
public class IslaEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "`id`")
	private Integer id;

	@Column(name = "`nombre`")
	private String nombre;

	@OneToMany(mappedBy = "isla")
	private List<PirataEntity> piratas;

	public IslaEntity() {
	}

	public IslaEntity(Integer id, String nombre) {
		super();
		this.id = id;
		this.nombre = nombre;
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

	public List<PirataEntity> getPiratas() {
		return piratas;
	}

	public void setPiratas(List<PirataEntity> piratas) {
		this.piratas = piratas;
	}
}
