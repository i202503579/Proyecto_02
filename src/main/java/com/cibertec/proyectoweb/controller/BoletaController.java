package com.cibertec.proyectoweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cibertec.proyectoweb.entity.BoletaEntity;
import com.cibertec.proyectoweb.repository.IBoletaRepository;
import com.cibertec.proyectoweb.repository.IClienteRepository;
import com.cibertec.proyectoweb.repository.IDocReferenciadosRepository;
import com.cibertec.proyectoweb.repository.ISucursalRepository;
import com.cibertec.proyectoweb.repository.ITarjetaRipleyRepository;

@Controller
@RequestMapping("/web/boleta")
public class BoletaController {

	private final IBoletaRepository repositorioBoleta;
	private final IClienteRepository repositorioCliente;
	private final IDocReferenciadosRepository repositorioDocReferenciados;
	private final ISucursalRepository repositorioSucursal;
	private final ITarjetaRipleyRepository repositorioTarjetaRipley;
	
	public BoletaController(IBoletaRepository repositorioBoleta, IClienteRepository repositorioCliente,
			IDocReferenciadosRepository repositorioDocReferenciados, ISucursalRepository repositorioSucursal,
			ITarjetaRipleyRepository repositorioTarjetaRipley) {
		this.repositorioBoleta = repositorioBoleta;
		this.repositorioCliente = repositorioCliente;
		this.repositorioDocReferenciados = repositorioDocReferenciados;
		this.repositorioSucursal = repositorioSucursal;
		this.repositorioTarjetaRipley = repositorioTarjetaRipley;
	}
	
	@GetMapping({"","/","/inicio"})
	public String inicio(Model modelo) {
		modelo.addAttribute("listaBoleta", repositorioBoleta.findAll());
		modelo.addAttribute("boleta", new BoletaEntity());
		modelo.addAttribute("comboCliente", repositorioCliente.findAll());
		modelo.addAttribute("comboDocReferenciados", repositorioDocReferenciados.findAll());
		modelo.addAttribute("comboSucursal", repositorioSucursal.findAll());
		modelo.addAttribute("comboTarjetaRipley", repositorioTarjetaRipley.findAll());
		return "boleta";
	}
	
	@PostMapping("/guardar")
	public String guardar(BoletaEntity objBoleta) {
		repositorioBoleta.save(objBoleta);
		return "redirect:/web/boleta/inicio";
	}
	
}
