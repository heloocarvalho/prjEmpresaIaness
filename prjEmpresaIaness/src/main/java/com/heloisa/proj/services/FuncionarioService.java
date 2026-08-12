package com.heloisa.proj.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.heloisa.proj.entities.Funcionarios;
import com.heloisa.proj.repositories.FuncionariosRepository;

@Service
public class FuncionarioService {
private final FuncionariosRepository funcionarioRepository;
	
	public FuncionarioService(FuncionariosRepository funcionariosRepository) {
		this.funcionarioRepository = funcionariosRepository;
	}
	public Funcionarios salvarFuncionarios(Funcionarios funcionarios) {
		return funcionarioRepository.save(funcionarios);
	}
	  
	public Funcionarios getFuncionariosById(Long id) {
		return funcionarioRepository.findById(id).orElse(null);
	}

	public List<Funcionarios> getAllFuncionario(){
		return funcionarioRepository.findAll();
	}
}
