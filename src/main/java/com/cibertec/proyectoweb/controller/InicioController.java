package com.cibertec.proyectoweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class InicioController {
	
	 @GetMapping("/web/inicio")
	    public String mostrarInicio() {
	        return "inicio";
	    }

	 @GetMapping("")
	    public String redirigirInicio() {
	        return "redirect:/web/inicio";
	  	}
}
