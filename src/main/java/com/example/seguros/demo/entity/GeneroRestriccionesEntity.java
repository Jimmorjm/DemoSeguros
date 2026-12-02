package com.example.seguros.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "GENERO_RESTRICCIONES")
public class GeneroRestriccionesEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID")
	private Integer id;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_GENERO", nullable = false)
	private GenerosEntity genero;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_RESTRICCION", nullable = false)
	private RestriccionesEntity restriccion;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public GenerosEntity getGenero() {
		return genero;
	}

	public void setGenero(GenerosEntity genero) {
		this.genero = genero;
	}

	public RestriccionesEntity getRestriccion() {
		return restriccion;
	}

	public void setRestriccion(RestriccionesEntity restriccion) {
		this.restriccion = restriccion;
	}

}
