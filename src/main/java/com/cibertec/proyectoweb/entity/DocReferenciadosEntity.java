package com.cibertec.proyectoweb.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table( name="Doc_Referenciados")
public class DocReferenciadosEntity {
	
	@Id
	@Column(name="nro_oc")
	private Long nroOc;
	
	@Column(name="tipo_documento", length = 40,nullable = false)
	private String tipoDocumento;
	
	@Column(name="fecha_oc",nullable = false)
	private LocalDate fechaOc;
	
	@OneToMany(mappedBy = "nroOc")
	private List<BoletaEntity> boleta = new ArrayList<>();
	
	public DocReferenciadosEntity() {}

	public DocReferenciadosEntity(Long nroOc, String tipoDocumento, LocalDate fechaOc, List<BoletaEntity> boleta) {
		this.nroOc = nroOc;
		this.tipoDocumento = tipoDocumento;
		this.fechaOc = fechaOc;
		this.boleta = boleta;
	}

	public Long getNroOc() {
		return nroOc;
	}

	public void setNroOc(Long nroOc) {
		this.nroOc = nroOc;
	}

	public String getTipoDocumento() {
		return tipoDocumento;
	}

	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}

	public LocalDate getFechaOc() {
		return fechaOc;
	}

	public void setFechaOc(LocalDate fechaOc) {
		this.fechaOc = fechaOc;
	}

	public List<BoletaEntity> getBoleta() {
		return boleta;
	}

	public void setBoleta(List<BoletaEntity> boleta) {
		this.boleta = boleta;
	}
	
	
}
