package com.cibertec.proyectoweb.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Cliente")
public class ClienteEntity {

	@Id
	
	@Column(name = "ruc_cliente", unique = true, nullable = false, length = 11)
	private Long rucCliente;
	
	@Column(name = "nom_cliente", length = 100, nullable = false, unique = false)
	private String nomCliente;
	
	@OneToMany(mappedBy = "rucCliente")
	private List<BoletaEntity> boletas = new ArrayList<>();
	
	public ClienteEntity() {}
	
	public ClienteEntity(Long rucCliente, String nomCliente, List<BoletaEntity> boletas) {
		this.rucCliente = rucCliente;
		this.nomCliente = nomCliente;
		this.boletas = boletas;
	}

	public Long getRucCliente() {
		return rucCliente;
	}

	public void setRucCliente(Long rucCliente) {
		this.rucCliente = rucCliente;
	}

	public String getNomCliente() {
		return nomCliente;
	}

	public void setNomCliente(String nomCliente) {
		this.nomCliente = nomCliente;
	}

	public List<BoletaEntity> getBoletas() {
		return boletas;
	}

	public void setBoletas(List<BoletaEntity> boletas) {
		this.boletas = boletas;
	}
	
	
	
}
	