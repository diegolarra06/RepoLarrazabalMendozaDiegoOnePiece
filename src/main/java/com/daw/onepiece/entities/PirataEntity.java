package com.daw.onepiece.entities;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "`pirata`")
public class PirataEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "`id`")
	private Integer id;

	@Column(name = "`nombre`")
	private String nombre;

	@Column(name = "`frutaDelDiablo`")
	private String frutaDelDiablo;

	@Column(name = "`fechaNacimiento`")
	private LocalDate fechaNacimiento;

	@Column(name = "`estaActivo`")
	private Boolean estaActivo;

	@ManyToOne
	@JoinColumn(name = "`isla_id`")
	private IslaEntity isla;

	@OneToMany(mappedBy = "pirata")
	private List<ReclutamientoEntity> reclutamientos;

	@OneToMany(mappedBy = "pirata")
	private List<RecompensaEntity> recompensas;

	public PirataEntity() {
	}

	public PirataEntity(Integer id, String nombre, String frutaDelDiablo, LocalDate fechaNacimiento, Boolean estaActivo,
			IslaEntity isla) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.frutaDelDiablo = frutaDelDiablo;
		this.fechaNacimiento = fechaNacimiento;
		this.estaActivo = estaActivo;
		this.isla = isla;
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

	public String getFrutaDelDiablo() {
		return frutaDelDiablo;
	}

	public void setFrutaDelDiablo(String frutaDelDiablo) {
		this.frutaDelDiablo = frutaDelDiablo;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public Boolean getEstaActivo() {
		return estaActivo;
	}

	public void setEstaActivo(Boolean estaActivo) {
		this.estaActivo = estaActivo;
	}

	public IslaEntity getIsla() {
		return isla;
	}

	public void setIsla(IslaEntity isla) {
		this.isla = isla;
	}

	public List<ReclutamientoEntity> getReclutamientos() {
		return reclutamientos;
	}

	public void setReclutamientos(List<ReclutamientoEntity> reclutamientos) {
		this.reclutamientos = reclutamientos;
	}

	public List<RecompensaEntity> getRecompensas() {
		return recompensas;
	}

	public void setRecompensas(List<RecompensaEntity> recompensas) {
		this.recompensas = recompensas;
	}
}
