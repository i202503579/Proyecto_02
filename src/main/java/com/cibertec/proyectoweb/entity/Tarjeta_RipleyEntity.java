package com.cibertec.proyectoweb.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Tarjeta_Ripley")
public class Tarjeta_RipleyEntity {
	@Id
	@Column(name = "cod_aut", unique = true, nullable = false)
	private Long codAut;
	
	@Column(name="nro_unico",length = 50, nullable = false)
	private Long nroUnico;
	
	@Column(name="nro_venta", nullable = false)
	private Long nroVenta;
	
	@Column(name="fecha_pago", nullable = false)
	private LocalDate fechaPago;
	
	@Column(name="monto_financiar", nullable = false)
	private BigDecimal montoFinanciar;
	
	@Column(name="impuesto_timbres", nullable = false)
	private BigDecimal impuestoTimbres;
	
	@Column(name="tasa_mensual",length = 7, nullable = false)
	private BigDecimal tasaMensual;
	
	@Column(name="costo_total_credito", nullable = false)
	private BigDecimal costoTotalCredito;
	
	@Column(name="valor_cuota", nullable = false)
	private BigDecimal valorCuota;
	
	@Column(name="comision", nullable = false)
	private BigDecimal comision;
	
	@Column(name="fecha_primer_venc", nullable = false)
	private LocalDateTime fechaPrimVencimiento;
	
	@OneToMany(mappedBy = "codAut")
	private List<BoletaEntity> boletas;

	public Tarjeta_RipleyEntity() {
	}

	public Tarjeta_RipleyEntity(Long codAut, Long nroUnico, Long nroVenta, LocalDate fechaPago,
			BigDecimal montoFinanciar, BigDecimal impuestoTimbres, BigDecimal tasaMensual, BigDecimal costoTotalCredito,
			BigDecimal valorCuota, BigDecimal comision, LocalDateTime fechaPrimVencimiento,List<BoletaEntity> boletas) {
		this.codAut = codAut;
		this.nroUnico = nroUnico;
		this.nroVenta = nroVenta;
		this.fechaPago = fechaPago;
		this.montoFinanciar = montoFinanciar;
		this.impuestoTimbres = impuestoTimbres;
		this.tasaMensual = tasaMensual;
		this.costoTotalCredito = costoTotalCredito;
		this.valorCuota = valorCuota;
		this.comision = comision;
		this.fechaPrimVencimiento = fechaPrimVencimiento;
		this.boletas = boletas;
	}

	public Long getCodAut() {
		return codAut;
	}

	public void setCodAut(Long codAut) {
		this.codAut = codAut;
	}

	public Long getNroUnico() {
		return nroUnico;
	}

	public void setNroUnico(Long nroUnico) {
		this.nroUnico = nroUnico;
	}

	public Long getNroVenta() {
		return nroVenta;
	}

	public void setNroVenta(Long nroVenta) {
		this.nroVenta = nroVenta;
	}

	public LocalDate getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(LocalDate fechaPago) {
		this.fechaPago = fechaPago;
	}

	public BigDecimal getMontoFinanciar() {
		return montoFinanciar;
	}

	public void setMontoFinanciar(BigDecimal montoFinanciar) {
		this.montoFinanciar = montoFinanciar;
	}

	public BigDecimal getImpuestoTimbres() {
		return impuestoTimbres;
	}

	public void setImpuestoTimbres(BigDecimal impuestoTimbres) {
		this.impuestoTimbres = impuestoTimbres;
	}

	public BigDecimal getTasaMensual() {
		return tasaMensual;
	}

	public void setTasaMensual(BigDecimal tasaMensual) {
		this.tasaMensual = tasaMensual;
	}

	public BigDecimal getCostoTotalCredito() {
		return costoTotalCredito;
	}

	public void setCostoTotalCredito(BigDecimal costoTotalCredito) {
		this.costoTotalCredito = costoTotalCredito;
	}

	public BigDecimal getValorCuota() {
		return valorCuota;
	}

	public void setValorCuota(BigDecimal valorCuota) {
		this.valorCuota = valorCuota;
	}

	public BigDecimal getComision() {
		return comision;
	}

	public void setComision(BigDecimal comision) {
		this.comision = comision;
	}

	public LocalDateTime getFechaPrimVencimiento() {
		return fechaPrimVencimiento;
	}

	public void setFechaPrimVencimiento(LocalDateTime fechaPrimVencimiento) {
		this.fechaPrimVencimiento = fechaPrimVencimiento;
	}

	public void setBoletas(List<BoletaEntity> boletas) {
	this.boletas = boletas;
	}
	
	
	
}
