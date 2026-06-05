package com.cibertec.proyectoweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cibertec.proyectoweb.entity.ClienteEntity;
import com.cibertec.proyectoweb.repository.IClienteRepository;

@Controller
@RequestMapping("/web/cliente")
public class ClienteController {
	
	private final IClienteRepository repositorioCliente;
	
	public ClienteController(IClienteRepository repositorioCliente) {
		this.repositorioCliente = repositorioCliente;
	}
	
	@GetMapping({"/", "","/inicio"})
	public String inicio(Model model) {
		model.addAttribute("listaCliente", repositorioCliente.findAll());
		model.addAttribute("cliente", new ClienteEntity());
		return "cliente";
	}
	
	@PostMapping("/guardar")
	public String guardar(ClienteEntity objCliente) {
		repositorioCliente.save(objCliente);
		return "redirect:/web/cliente/inicio";
	}
}
