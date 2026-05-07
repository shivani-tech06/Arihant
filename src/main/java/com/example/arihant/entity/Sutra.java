package com.example.arihant.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sutra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sutraId;

    @Column(nullable = false)
    private String sutraName;

    @Column(length = 2000)
    private String description;
}