package com.teste.posto_combustivel.Service;

import com.teste.posto_combustivel.Infrasctructure.entities.Abastecimento;
import com.teste.posto_combustivel.Infrasctructure.entities.BombasDeCombustiveis;
import com.teste.posto_combustivel.Infrasctructure.repositories.AbastacimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor

public class AbastecimentoService {

    private final AbastacimentoRepository abastacimentoRepository;
    private final BombaDeCombustivelService bombaDeCombustivelService;

    public void abastecer(Integer idBomba, Long litros){
        BombasDeCombustiveis bomba = bombaDeCombustivelService.buscarBombaCombustivelPorId(idBomba);
        BigDecimal valorTotal = bomba.getTiposDeCombustivel().getPrecoPorLitro().multiply(BigDecimal.valueOf(litros));

        Abastecimento abastecimento = Abastecimento.builder().dataAbastecimento(LocalDate.now()).
                bombasDeCombustiveis(bomba)
                .valorTotal(valorTotal)
                .quantidadeLitros(litros)
                .build();

        abastacimentoRepository.save(abastecimento);



    }

    public List<Abastecimento> buscarAbastecimento() {
        return abastacimentoRepository.findAll();
    }

}
