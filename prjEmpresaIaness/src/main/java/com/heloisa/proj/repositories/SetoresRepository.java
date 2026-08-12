package com.heloisa.proj.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.heloisa.proj.entities.Setores;

@Repository
public interface SetoresRepository extends JpaRepository<Setores, Long> {

}
