package com.cibertec.proyectoweb.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Sucursal")
public class SucursalEntity {
	@Id
	@Column(name = "num_sucursal", unique = true, nullable = false)
	private Long numSucursal;
	
	@Column(name="direccion_despacho", length = 80, nullable = false)
	private String direccionDespacho;
	
	@Column(name="region", length = 50, nullable = false)
	private String region;
	
	@Column(name="comuna", length = 40, nullable = false)
	private String comuna;
	
	@OneToMany(mappedBy = "numSucursal")
	private List<BoletaEntity> boleta = new ArrayList<>();
	
	public SucursalEntity(){}

	public SucursalEntity(Long numSucursal, String direccionDespacho, String region, String comuna,
			List<BoletaEntity> boleta) {
		this.numSucursal = numSucursal;
		this.direccionDespacho = direccionDespacho;
		this.region = region;
		this.comuna = comuna;
		this.boleta = boleta;
	}

	public Long getNumSucursal() {
		return numSucursal;
	}

	public void setNumSucursal(Long numSucursal) {
		this.numSucursal = numSucursal;
	}

	public String getDireccionDespacho() {
		return direccionDespacho;
	}

	public void setDireccionDespacho(String direccionDespacho) {
		this.direccionDespacho = direccionDespacho;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public String getComuna() {
		return comuna;
	}

	public void setComuna(String comuna) {
		this.comuna = comuna;
	}

	public List<BoletaEntity> getBoleta() {
		return boleta;
	}

	public void setBoleta(List<BoletaEntity> boleta) {
		this.boleta = boleta;
	}
	
	
}
