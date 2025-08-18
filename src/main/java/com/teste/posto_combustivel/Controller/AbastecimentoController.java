package com.teste.posto_combustivel.Controller;

import com.teste.posto_combustivel.Infrasctructure.entities.Abastecimento;
import com.teste.posto_combustivel.Service.AbastecimentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/abastecimentos")
public class AbastecimentoController {

    private final AbastecimentoService abastecimentoService;

    @PostMapping("/abastecer")
    public ResponseEntity<Void> abastecer(@RequestParam("quantidadeEmLitros") Long litros,
                                          @RequestParam("idBomba") Integer idBomba) {
        abastecimentoService.abastecer(idBomba, litros);
        return ResponseEntity.accepted().build();
    }

    @GetMapping
    public ResponseEntity<List<Abastecimento>> buscarAbastecimentos() {
        return ResponseEntity.ok(abastecimentoService.buscarAbastecimento());
    }
}
