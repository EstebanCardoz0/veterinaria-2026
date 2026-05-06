package com.veterinaria.veterinaria.repository;

import org.springframework.stereotype.Repository;
import com.veterinaria.veterinaria.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

@Repository
public interface IMascotaRepository

    extends JpaRepository<Mascota, Long> {

  List<Mascota> findByEspecieAndRaza(String especie, String raza);

}
