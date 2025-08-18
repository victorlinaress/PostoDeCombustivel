package com.teste.posto_combustivel.Service;

import com.teste.posto_combustivel.Infrasctructure.entities.BombasDeCombustiveis;
import com.teste.posto_combustivel.Infrasctructure.entities.TiposDeCombustivel;
import com.teste.posto_combustivel.Infrasctructure.repositories.BombaDeCombustivelRepository;
import com.teste.posto_combustivel.Infrasctructure.repositories.TiposDeCombustiveisRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor

public class TiposDeCombustivelService {

    private final TiposDeCombustiveisRepository tiposDeCombustiveisRepository;

    public void criar(TiposDeCombustivel tiposDeCombustivel ) {
        tiposDeCombustiveisRepository.save(tiposDeCombustivel); //criação do tipo de combustivel
    }
    public TiposDeCombustivel buscarTiposDeCombustivelPorId(Integer id) {
        return tiposDeCombustiveisRepository.findById(id)
                .orElseThrow(() -> new NullPointerException("Tipo de combustível não encontrado pelo ID"));
    }

    public List<TiposDeCombustivel> buscarTiposDeCombustivel(){
        return tiposDeCombustiveisRepository.findAll();
    }

    @Transactional
    public void deletarTipoDeCombustivel(Integer id){
        tiposDeCombustiveisRepository.deleteById(id);
    }

    public void alterarTipoDeCombustivel(Integer id, TiposDeCombustivel tiposDeCombustivel){
        TiposDeCombustivel bomba = buscarTiposDeCombustivelPorId(id);
        tiposDeCombustivel.setId(bomba.getId());
        tiposDeCombustiveisRepository.save(tiposDeCombustivel);
    }









}
