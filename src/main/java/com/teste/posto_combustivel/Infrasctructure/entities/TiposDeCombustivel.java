package com.teste.posto_combustivel.Infrasctructure.entities;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tipos_de_combustiveis")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class TiposDeCombustivel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //vai gerar automaticamente o ID
    private Integer id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "preco_por_litro")
    private BigDecimal precoPorLitro;


}
