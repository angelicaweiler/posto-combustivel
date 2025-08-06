package com.javanauta.posto_combustivel.service;

import com.javanauta.posto_combustivel.infrastructure.entities.BombasDeCombustivel;
import com.javanauta.posto_combustivel.infrastructure.repositories.BombaDeCombustiveRepostory;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BombaDeCombustivelService {

    private final BombaDeCombustiveRepostory bombaDeCombustiveRepostory;

    public void criar(BombasDeCombustivel bombasDeCombustivel){
        bombaDeCombustiveRepostory.save(bombasDeCombustivel);
    }

    public BombasDeCombustivel buscarBombaCombustivelPorId(Integer id){
        return bombaDeCombustiveRepostory.findById(id).orElseThrow(() ->
                new NullPointerException("Bomba de combustível não encontrada pelo id" + id));
    }

    public List<BombasDeCombustivel> buscarBombasDeCombustivel(){
        return bombaDeCombustiveRepostory.findAll();
    }

    @Transactional
    public void deletarBombaCombustivel(Integer id){
        bombaDeCombustiveRepostory.deleteById(id);
    }

    public void alterarBombaCombustivel(Integer id, BombasDeCombustivel bombasDeCombustivel){
        BombasDeCombustivel bomba = buscarBombaCombustivelPorId(id);
        bombasDeCombustivel.setId(bomba.getId());
        bombaDeCombustiveRepostory.save(bombasDeCombustivel);
    }
}
