package com.teste.posto_combustivel.Infrasctructure.repositories;

import com.teste.posto_combustivel.Infrasctructure.entities.BombasDeCombustiveis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BombaDeCombustivelRepository extends JpaRepository<BombasDeCombustiveis, Integer> {


}
