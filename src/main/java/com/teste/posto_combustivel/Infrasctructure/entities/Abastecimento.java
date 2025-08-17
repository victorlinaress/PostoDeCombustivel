package com.teste.posto_combustivel.Infrasctructure.entities;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "abastecimento")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Abastecimento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //vai gerar automaticamente o ID
    private Integer id;

    @OneToOne
    @JoinColumn (name = "bomba_de_combustivel_id")
    private BombasDeCombustiveis bombasDeCombustiveis;

    @Column (name = "data_abastecimento")
    private LocalDate dataAbastecimento;

    @Column (name = "valor_total")
    private BigDecimal valorTotal;

    @Column (name ="quantidade_litros")
    private Long quantidadeLitros;


}
