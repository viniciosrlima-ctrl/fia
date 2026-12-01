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
@Entity(name = "tempo_de_volta")
public class TempoDeVolta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true, nullable = false)
    private Integer id;

    @Column(name = "minutos", nullable = false)
    private int minutos;

    @Column(name = "segundos", nullable = false)
    private int segundos;

    @Column(name = "ms", nullable = false)
    private int ms;

    @Column(name = "pista", nullable = false)
    private String pista;

    @ManyToOne
    private Carro carro;

    @ManyToOne
    private Piloto piloto;



}
