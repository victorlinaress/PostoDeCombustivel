package com.teste.posto_combustivel.Controller;

import com.teste.posto_combustivel.Infrasctructure.entities.BombasDeCombustiveis;
import com.teste.posto_combustivel.Service.BombaDeCombustivelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bombas")
public class BombasDeCombustivelController {

    private final BombaDeCombustivelService bombaDeCombustivelService;

    public BombasDeCombustivelController(BombaDeCombustivelService bombaDeCombustivelService) {
        this.bombaDeCombustivelService = bombaDeCombustivelService;
    }

    @PostMapping
    public ResponseEntity<Void> criar(@RequestBody BombasDeCombustiveis bombasDeCombustiveis) {
        bombaDeCombustivelService.criar(bombasDeCombustiveis);
        return ResponseEntity.accepted().build();
    }

    @GetMapping
    public ResponseEntity<List<BombasDeCombustiveis>> buscarBombasDeCombustivel() {
        return ResponseEntity.ok(bombaDeCombustivelService.buscarBombasDeCombustivel());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BombasDeCombustiveis> buscarBombaPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(bombaDeCombustivelService.buscarBombaCombustivelPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarBomba(@PathVariable Integer id) {
        bombaDeCombustivelService.deletarBombaCombustivel(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> alterarBomba(@PathVariable Integer id,
                                             @RequestBody BombasDeCombustiveis bomba) {
        bombaDeCombustivelService.alterarBombaCombustivel(id, bomba);
        return ResponseEntity.ok().build();
    }
}
