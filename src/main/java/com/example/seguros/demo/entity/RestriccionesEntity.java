package com.example.seguros.demo.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "RESTRICCIONES")
public class RestriccionesEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_RESTRICCION")
	private Integer idRestricciones;
	@Column(name = "EDAD_MAXIMA")
	private Integer edadMaxima;
	@Column(name = "EDAD_MINIMA")
	private Integer edadMinima;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_SEGURO", nullable = false)
	private SegurosEntity seguro;
	@OneToMany(mappedBy = "restriccion", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<GeneroRestriccionesEntity> generos;

	public SegurosEntity getSeguro() {
		return seguro;
	}

	public void setSeguro(SegurosEntity seguro) {
		this.seguro = seguro;
	}

	public Integer getIdRestricciones() {
		return idRestricciones;
	}

	public void setIdRestricciones(Integer idRestricciones) {
		this.idRestricciones = idRestricciones;
	}

	public Integer getEdadMaxima() {
		return edadMaxima;
	}

	public void setEdadMaxima(Integer edadMaxima) {
		this.edadMaxima = edadMaxima;
	}

	public Integer getEdadMinima() {
		return edadMinima;
	}

	public void setEdadMinima(Integer edadMinima) {
		this.edadMinima = edadMinima;
	}

	public List<GeneroRestriccionesEntity> getGeneros() {
		return generos;
	}

	public void setGeneros(List<GeneroRestriccionesEntity> generos) {
		this.generos = generos;
	}

}
