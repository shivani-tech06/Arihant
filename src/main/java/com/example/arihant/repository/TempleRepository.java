package com.example.arihant.repository;

import com.example.arihant.entity.Temple;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TempleRepository
        extends JpaRepository<Temple, Long> {
}