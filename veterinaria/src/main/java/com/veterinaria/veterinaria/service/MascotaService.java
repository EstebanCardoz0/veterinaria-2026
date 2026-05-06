package com.veterinaria.veterinaria.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.veterinaria.veterinaria.model.Mascota;
import com.veterinaria.veterinaria.repository.IMascotaRepository;

@Service
public class MascotaService implements IMascotaService {

  @Autowired
 private IMascotaRepository mascoRepo;

  @Override
  public Mascota save(Mascota mascota) {
    return mascota;
  }

  @Override
  public Mascota update(Long id, Mascota mascota) {
    return mascota;
  }

  @Override
  public void delete(Long id) {
  }

  @Override
  public Mascota getById(Long id) {
    return null;
  }

  @Override
  public List<Mascota> getAll() {
    return List.of();
  }
}
