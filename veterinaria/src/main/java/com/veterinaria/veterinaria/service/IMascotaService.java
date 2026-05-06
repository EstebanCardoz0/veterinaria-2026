package com.veterinaria.veterinaria.service;

import java.util.List;

import com.veterinaria.veterinaria.model.Mascota;

public interface IMascotaService {

  
  Mascota save(Mascota mascota);

  Mascota getById(Long id);

  List<Mascota> getAll();

  void delete(Long id);

  Mascota update(Long id, Mascota mascota);
  
}
