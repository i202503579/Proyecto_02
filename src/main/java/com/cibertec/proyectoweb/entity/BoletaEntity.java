package com.cibertec.proyectoweb.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Boleta")
public class BoletaEntity {

	@Id
	
	@Column(name = "nro_boleta", nullable = false, unique = true)
	private Long nroBoleta;
	
	@Column(name = "direccion_matriz", length = 150, nullable = false)
	private String direccionMatriz;
	
	@ManyToOne
	@JoinColumn(name = "num_sucursal", nullable = false)
	private SucursalEntity numSucursal;
	
	@Column(name = "num_caja", nullable = false)
	private Long numCaja;
	
	@Column(name = "fecha_emision", nullable = false)
	private LocalDate fechaEmision;
	
	@Column(name = "nro_trans", nullable = false, unique = true)
	private Long nroTrans;
	
	@Column(name = "cod_regalo", nullable = true)
	private Long codRegalo;
	
	@ManyToOne
	@JoinColumn(name = "cod_aut", nullable = false)
	private Tarjeta_RipleyEntity codAut;
	
	@ManyToOne
	@JoinColumn(name = "ruc_cliente", nullable = false)
	private ClienteEntity rucCliente;
	
	@ManyToOne
	@JoinColumn(name = "nro_oc", nullable = false)
	private DocReferenciadosEntity nroOc;
	
	public BoletaEntity() {}

	public BoletaEntity(Long nroBoleta, String direccionMatriz, SucursalEntity numSucursal, Long numCaja,
			LocalDate fechaEmision, Long nroTrans, Long codRegalo, Tarjeta_RipleyEntity codAut,
			ClienteEntity rucCliente, DocReferenciadosEntity nroOc) {
		this.nroBoleta = nroBoleta;
		this.direccionMatriz = direccionMatriz;
		this.numSucursal = numSucursal;
		this.numCaja = numCaja;
		this.fechaEmision = fechaEmision;
		this.nroTrans = nroTrans;
		this.codRegalo = codRegalo;
		this.codAut = codAut;
		this.rucCliente = rucCliente;
		this.nroOc = nroOc;
	}

	public Long getNroBoleta() {
		return nroBoleta;
	}

	public void setNroBoleta(Long nroBoleta) {
		this.nroBoleta = nroBoleta;
	}

	public String getDireccionMatriz() {
		return direccionMatriz;
	}

	public void setDireccionMatriz(String direccionMatriz) {
		this.direccionMatriz = direccionMatriz;
	}

	public SucursalEntity getNumSucursal() {
		return numSucursal;
	}

	public void setNumSucursal(SucursalEntity numSucursal) {
		this.numSucursal = numSucursal;
	}

	public Long getNumCaja() {
		return numCaja;
	}

	public void setNumCaja(Long numCaja) {
		this.numCaja = numCaja;
	}

	public LocalDate getFechaEmision() {
		return fechaEmision;
	}

	public void setFechaEmision(LocalDate fechaEmision) {
		this.fechaEmision = fechaEmision;
	}

	public Long getNroTrans() {
		return nroTrans;
	}

	public void setNroTrans(Long nroTrans) {
		this.nroTrans = nroTrans;
	}

	public Long getCodRegalo() {
		return codRegalo;
	}

	public void setCodRegalo(Long codRegalo) {
		this.codRegalo = codRegalo;
	}

	public Tarjeta_RipleyEntity getCodAut() {
		return codAut;
	}

	public void setCodAut(Tarjeta_RipleyEntity codAut) {
		this.codAut = codAut;
	}

	public ClienteEntity getRucCliente() {
		return rucCliente;
	}

	public void setRucCliente(ClienteEntity rucCliente) {
		this.rucCliente = rucCliente;
	}

	public DocReferenciadosEntity getNroOc() {
		return nroOc;
	}

	public void setNroOc(DocReferenciadosEntity nroOc) {
		this.nroOc = nroOc;
	}
	
	
	
}
