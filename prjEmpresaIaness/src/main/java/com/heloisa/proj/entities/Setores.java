package com.heloisa.proj.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="tb_Setores")
public class Setores {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long idSet;
	
	private String nomeSet;
	
	
	Setores(){
		
	}


	public Long getIdSet() {
		return idSet;
	}


	public void setIdSet(Long idSet) {
		this.idSet = idSet;
	}


	public String getNomeSet() {
		return nomeSet;
	}


	public void setNomeSet(String nomeSet) {
		this.nomeSet = nomeSet;
	}


	public Setores(Long idSet, String nomeSet) {
		super();
		this.idSet = idSet;
		this.nomeSet = nomeSet;
	}

	
	
	

}
