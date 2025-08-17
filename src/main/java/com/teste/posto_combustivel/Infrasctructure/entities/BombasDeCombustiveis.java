package com.teste.posto_combustivel.Infrasctructure.entities;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bombas_de_combustiveis")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class BombasDeCombustiveis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //vai gerar automaticamente o ID
    private Integer id;

    @Column(name = "nome")
    private String nome;
    @ManyToOne
    @JoinColumn(name = "column_id") //vai guardar o id
    private TiposDeCombustivel tiposDeCombustivel;




}
