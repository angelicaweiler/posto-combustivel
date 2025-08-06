package com.javanauta.posto_combustivel.infrastructure.repositories;

import com.javanauta.posto_combustivel.infrastructure.entities.TiposDeCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoDeCombustivelRepostory extends JpaRepository<TiposDeCombustivel, Integer> {
}
