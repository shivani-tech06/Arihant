package com.example.arihant.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "temples")
@Data
public class Temple {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "temple_name")
    private String templeName;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Locations location;

    @ManyToOne
    @JoinColumn(name = "tirthankara_id")
    private Tirthankara tirthankara;

    @Column(columnDefinition = "TEXT")
    private String description;
}