package com.example.arihant.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tirthankaras")
@Data
public class Tirthankara {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "symbol_name")
    private String symbolName;

    private String birthplace;

    @Column(name = "nirvana_place")
    private String nirvanaPlace;
}