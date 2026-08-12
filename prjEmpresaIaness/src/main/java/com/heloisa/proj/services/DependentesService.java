package com.heloisa.proj.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.heloisa.proj.entities.Dependentes;
import com.heloisa.proj.repositories.DependentesRepository;

@Service
public class DependentesService {
	private final DependentesRepository dependenteRepository;
	

	public DependentesService(DependentesRepository dependenteRepository) {
		this.dependenteRepository = dependenteRepository;
	}
	public Dependentes salvarDependentes(Dependentes dependente) {
		return dependenteRepository.save(dependente);
	}
	  
	public Dependentes getDependentesById(Long id) {
		return dependenteRepository.findById(id).orElse(null);
	}

	public List<Dependentes> getAllDependentes(){
		return dependenteRepository.findAll();
	}

		

}
