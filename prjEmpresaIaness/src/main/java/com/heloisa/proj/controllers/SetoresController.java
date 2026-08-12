package com.heloisa.proj.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.heloisa.proj.entities.Setores;
import com.heloisa.proj.services.SetoresService;

@RestController
@RequestMapping("/setores")

public class SetoresController {
	private final SetoresService service;

	 public SetoresController(SetoresService service) {
	        this.service = service;
	    }

	    @PostMapping("/save")
	    public Setores salvarSetor(@RequestBody Setores setor) {
	        return service.salvarSetores(setor);
	    }
	    
	    @GetMapping("/all")
	    public List<Setores> getAllSetores() {
	        return service.getAllSetores();
	    }

	    @GetMapping("/{id}")
	    public Setores getSetorById(@PathVariable Long id) {
	        return service.getSetoresById(id);
	    }
	}
