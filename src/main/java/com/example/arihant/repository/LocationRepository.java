package com.example.arihant.repository;

import com.example.arihant.entity.Locations;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRepository
        extends JpaRepository<Locations, Long> {
}