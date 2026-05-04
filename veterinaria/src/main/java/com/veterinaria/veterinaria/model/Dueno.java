package com.veterinaria.veterinaria.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="duenos")
public class Dueno {

  @Id @GeneratedValue(strategy= GenerationType.IDENTITY);
  
}
