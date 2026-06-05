package com.cibertec.proyectoweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.cibertec.proyectoweb.entity.DocReferenciadosEntity;
import com.cibertec.proyectoweb.repository.IDocReferenciadosRepository;

@Controller
@RequestMapping("/web/docReferenciados")
public class DocReferenciadosController {
	private final IDocReferenciadosRepository repositorioDocReferenciados;

	public DocReferenciadosController(IDocReferenciadosRepository repositorioDocReferenciados) {
		this.repositorioDocReferenciados = repositorioDocReferenciados;
	}
	
	@GetMapping({"/", "", "/inicio"})
	public String inicio (Model model){
		model.addAttribute("listaDocReferens",repositorioDocReferenciados.findAll());
		model.addAttribute("docReferenciado", new DocReferenciadosEntity());
		return "docReferenciados";
	}
	
	@PostMapping("/guardar")
	public String guardar(DocReferenciadosEntity objDocReferens) {
		repositorioDocReferenciados.save(objDocReferens);
		return "redirect:/web/docReferenciados/inicio";
	}
}
