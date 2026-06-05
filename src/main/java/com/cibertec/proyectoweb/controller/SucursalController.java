package com.cibertec.proyectoweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cibertec.proyectoweb.entity.SucursalEntity;
import com.cibertec.proyectoweb.repository.ISucursalRepository;

@Controller
@RequestMapping("/web/sucursal")
public class SucursalController {
	
	private final ISucursalRepository repositorioSucursal;

	public SucursalController(ISucursalRepository repositorioSucursal) {
		this.repositorioSucursal = repositorioSucursal;
	}
	
	@GetMapping({"/", "", "/inicio"})
	public String inicio (Model model){
		model.addAttribute("listaSucursal",repositorioSucursal.findAll());
		model.addAttribute("sucursal", new SucursalEntity());
		return "sucursal";
	}
	
	@PostMapping("/guardar")
	public String guardar(SucursalEntity objSucursal) {
		repositorioSucursal.save(objSucursal);
		return "redirect:/web/sucursal/inicio";
	}
}
