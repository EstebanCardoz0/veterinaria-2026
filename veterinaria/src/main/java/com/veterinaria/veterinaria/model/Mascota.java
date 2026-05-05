package com.veterinaria.veterinaria.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data @Entity
public class Mascota {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY )
  private Long id;
  private String nombre;
  private String especie;
  private String raza;
  private String color;

  @ManyToOne @JoinColumn(name="dueno_id")
  private Dueno dueno;


}
