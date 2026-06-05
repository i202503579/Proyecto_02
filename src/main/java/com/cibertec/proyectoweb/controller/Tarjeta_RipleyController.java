package com.cibertec.proyectoweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cibertec.proyectoweb.entity.Tarjeta_RipleyEntity;
import com.cibertec.proyectoweb.repository.ITarjetaRipleyRepository;


@Controller
@RequestMapping("/web/tarjeta_Ripley")
public class Tarjeta_RipleyController {
	private final ITarjetaRipleyRepository repositorioTarjeta;
	
	public Tarjeta_RipleyController (ITarjetaRipleyRepository repositorioTarjeta) {
		this.repositorioTarjeta = repositorioTarjeta;
	}
	
	@GetMapping({"/", "", "/inicio"})
	public String inicio (Model model) {
		model.addAttribute("listaTarjeta" , repositorioTarjeta.findAll());
		model.addAttribute("tarjeta_Ripley", new Tarjeta_RipleyEntity());
		return "tarjeta_Ripley";
	}
	
	@PostMapping ("/guardar")
	public String guardar(Tarjeta_RipleyEntity objTarjeta) {
		repositorioTarjeta.save(objTarjeta);
		return "redirect:/web/tarjeta_Ripley/inicio";
	}
}
