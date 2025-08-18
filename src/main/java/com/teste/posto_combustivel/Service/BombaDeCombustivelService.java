package com.teste.posto_combustivel.Service;

import com.teste.posto_combustivel.Infrasctructure.entities.BombasDeCombustiveis;
import com.teste.posto_combustivel.Infrasctructure.repositories.BombaDeCombustivelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor



public class BombaDeCombustivelService {
    private final BombaDeCombustivelRepository bombaDeCombustivelRepository;

    public void criar (BombasDeCombustiveis bombasDeCombustiveis){
        bombaDeCombustivelRepository.save(bombasDeCombustiveis);

    }

    public List<BombasDeCombustiveis> buscarBombasDeCombustivel() {
        return bombaDeCombustivelRepository.findAll();
    }


    public BombasDeCombustiveis buscarBombaCombustivelPorId(Integer id) {
        return bombaDeCombustivelRepository.findById(id)
                .orElseThrow(() -> new NullPointerException("Bomba de combustivel não encontrada pelo ID"));
    }

    public void deletarBombaCombustivel(Integer id){
        bombaDeCombustivelRepository.deleteById(id);
    }

    public void alterarBombaCombustivel(Integer id, BombasDeCombustiveis bombasDeCombustiveis){
        BombasDeCombustiveis bomba = buscarBombaCombustivelPorId(id);
        bombasDeCombustiveis.setId(bomba.getId()); //se ele existe, vamos gravar o dado
        bombaDeCombustivelRepository.save(bombasDeCombustiveis);
    }




}
