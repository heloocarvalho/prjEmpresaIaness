package com.heloisa.proj.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.heloisa.proj.entities.Dependentes;

@Repository
public interface DependentesRepository extends JpaRepository< Dependentes, Long>{
	

}
