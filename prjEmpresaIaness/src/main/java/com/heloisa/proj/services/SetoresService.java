package com.heloisa.proj.services;



import java.util.List;

import org.springframework.stereotype.Service;

import com.heloisa.proj.entities.Setores;
import com.heloisa.proj.repositories.SetoresRepository;

@Service
public class SetoresService {
	private final SetoresRepository setoresRepository;
	
	public SetoresService(SetoresRepository setoresRepository) {
		this.setoresRepository = setoresRepository;
	}
	
	public Setores salvarSetores(Setores setores) {
		return setoresRepository.save(setores);
	}
	
	public Setores getSetoresById(Long idSet) {
		return setoresRepository.findById(idSet).orElse(null);
	}
	
	public List<Setores> getAllSetores(){
		return setoresRepository.findAll();
	}
}

