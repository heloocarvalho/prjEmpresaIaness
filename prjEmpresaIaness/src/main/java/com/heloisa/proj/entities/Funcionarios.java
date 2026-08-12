package com.heloisa.proj.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="tb_Funcionarios")
public class Funcionarios {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idFun;
	private String nomeFun;
	private double salarioFun;
	
	@ManyToOne
	private Setores setores;
	
	Funcionarios(){
		
	}

	public Funcionarios(Long idFun, String nomeFun, double salarioFun, Setores setores) {
		super();
		this.idFun = idFun;
		this.nomeFun = nomeFun;
		this.salarioFun = salarioFun;
		this.setores = setores;
	}



	public Long getIdFun() {
		return idFun;
	}

	public void setIdFun(Long idFun) {
		this.idFun = idFun;
	}

	public String getNome() {
		return nomeFun;
	}

	public void setNome(String nome) {
		this.nomeFun = nome;
	}

	public double getSalario() {
		return salarioFun;
	}

	public void setSalario(double salarioFun) {
		this.salarioFun = salarioFun;
	}

	public Setores getSetores() {
		return setores;
	}

	public void setSetores(Setores setores) {
		this.setores = setores;
	}
	
	
	

}
