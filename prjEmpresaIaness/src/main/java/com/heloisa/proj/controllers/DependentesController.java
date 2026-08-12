package com.heloisa.proj.controllers;

import java.util.List;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.heloisa.proj.entities.Dependentes;
import com.heloisa.proj.services.DependentesService;

@RestController
@RequestMapping("/Dependentes")
	public class DependentesController {
		private final DependentesService dependentesService;

	
		public DependentesController(DependentesService dependentesService) {
			this.dependentesService = dependentesService;
		}

		@GetMapping("/home")
		public String paginaInicial() {
			return "index";
		}
		
		@PostMapping
		public Dependentes criardependentes(@RequestBody Dependentes dependentes) {
			return dependentesService.salvarDependentes(dependentes);
		}
		
		@GetMapping("/{id}")
		public Dependentes buscaDependentesPorId(@PathVariable Long id) {
			return dependentesService.getDependentesById(id);
		}
		
		@GetMapping
		public List<Dependentes> listarTodosFornecedores() {
			return dependentesService.getAllDependentes();
		}
		
}
