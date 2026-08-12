package com.heloisa.proj.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="tb_Dependentes")
public class Dependentes {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idDep;
	private String nomeDep;
	
	@ManyToOne
	private Funcionarios funcionario;
	
	Dependentes(){
		
	}

	public Dependentes(Long idDep, String nomeDep, Funcionarios funcionario) {
		super();
		this.idDep = idDep;
		this.nomeDep = nomeDep;
		this.funcionario = funcionario;
	}



	public Long getIdDep() {
		return idDep;
	}

	public void setIdDep(Long idDep) {
		this.idDep = idDep;
	}

	public String getNome() {
		return nomeDep;
	}

	public void setNome(String nomeDep) {
		this.nomeDep = nomeDep;
	}

	public Funcionarios getFuncionario() {
		return funcionario;
	}

	public void setFuncionario(Funcionarios funcionario) {
		this.funcionario = funcionario;
	}

	
	
	
}
