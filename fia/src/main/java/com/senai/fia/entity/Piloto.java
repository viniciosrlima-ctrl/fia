package com.senai.fia.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor


    @Table
    @Entity(name = "piloto")
public class Piloto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id", unique = true, nullable = false)
    private Integer id;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "carteira", nullable = false)
    private String carteira;

    @Column(name = "numero", unique = true, nullable = false )
    private Integer numero;

    @Column(name = "idade")
    private int idade;

    @Column(name = "ponutacao")
    private double ponutacao;
}
