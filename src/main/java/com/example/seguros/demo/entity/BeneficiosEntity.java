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
@Table(name = "BENEFICIOS")
public class BeneficiosEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_BENEFICIOS")
	private Integer idBeneficios;
	@Column(name = "NOMBRE")
	private String nombe;
	@Column(name = "DESCRIPCION")
	private String descripcion;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_SEGURO", nullable = false)
	private SegurosEntity seguro;

	public Integer getIdBeneficios() {
		return idBeneficios;
	}

	public void setIdBeneficios(Integer idBeneficios) {
		this.idBeneficios = idBeneficios;
	}

	public String getNombe() {
		return nombe;
	}

	public void setNombe(String nombe) {
		this.nombe = nombe;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public SegurosEntity getSeguro() {
		return seguro;
	}

	public void setSeguro(SegurosEntity seguro) {
		this.seguro = seguro;
	}

}
