package com.heloisa.proj.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.heloisa.proj.entities.Funcionarios;
import com.heloisa.proj.services.FuncionarioService;

@RestController
@RequestMapping("/funcionarios")
	public class FuncionariosController {
		private final FuncionarioService funcionariosService;

		public FuncionariosController(FuncionarioService funcionariosService) {
			this.funcionariosService = funcionariosService;
		}

		@PostMapping("/salvar")
		public Funcionarios criardependentes(@RequestBody Funcionarios funcionarios) {
			return funcionariosService.salvarFuncionarios(funcionarios);
		}
		
		@GetMapping("/{id}")
		public Funcionarios buscaFuncionariosPorId(@PathVariable Long id) {
			return funcionariosService.getFuncionariosById(id);
		}
		
		@GetMapping
		public List<Funcionarios> listarTodosFuncionarios() {
			return funcionariosService.getAllFuncionario();
		}

}
