package com.teste.posto_combustivel.Controller;

import com.teste.posto_combustivel.Infrasctructure.entities.Abastecimento;
import com.teste.posto_combustivel.Service.AbastecimentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping

public class AbastecimentoController {

    private final AbastecimentoService abastecimentoService;

    public ResponseEntity<Void> abastecer (@RequestParam("quantidadeEmLitros") Long litros,
                                           @RequestParam("idBomba") Integer idBomba) {
        abastecimentoService.abastecer(idBomba, litros);
        return ResponseEntity.accepted().build();
    }
        @GetMapping
        public ResponseEntity <List<Abastecimento>> buscarAbastecimento(){
        return ResponseEntity.ok(abastecimentoService.buscarAbastecimento());




    }
}
