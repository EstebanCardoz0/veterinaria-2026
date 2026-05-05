package com.veterinaria.veterinaria.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.veterinaria.veterinaria.model.Dueno;

@Repository
public interface IDuenoRepository extends JpaRepository<Dueno, Long> {

  

  
}
