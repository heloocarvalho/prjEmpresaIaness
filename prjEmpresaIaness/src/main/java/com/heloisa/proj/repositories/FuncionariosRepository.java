package com.heloisa.proj.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.heloisa.proj.entities.Funcionarios;

@Repository
public interface FuncionariosRepository extends JpaRepository<Funcionarios, Long> {
	
	
}
