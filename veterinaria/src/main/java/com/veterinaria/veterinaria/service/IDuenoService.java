package com.veterinaria.veterinaria.service;

import java.util.List;

import com.veterinaria.veterinaria.model.Dueno;

public interface IDuenoService {

  
  Dueno save(Dueno dueno);

  Dueno getById(Long id);

  List<Dueno> getAll();

  void delete (Long id);

  Dueno update(Long id, Dueno dueno);
  
}
