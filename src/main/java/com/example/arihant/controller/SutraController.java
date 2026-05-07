package com.example.arihant.controller;

import com.example.arihant.dto.SutraRequest;
import com.example.arihant.entity.Sutra;
import com.example.arihant.service.SutraService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class SutraController {

    private final SutraService sutraService;

    @PostMapping("/user/sutras")
    public Sutra createSutra(
            @Valid @RequestBody SutraRequest request
    ) {

        return sutraService.createSutra(request);
    }

    @GetMapping("/user/sutras")
    public List<Sutra> getAllSutras() {

        return sutraService.getAllSutras();
    }

    @GetMapping("/user/sutras/{id}")
    public Sutra getSutraById(
            @PathVariable Long id
    ) {

        return sutraService.getSutraById(id);
    }

    @PutMapping("/admin/sutras/{id}")
    public Sutra updateSutra(
            @PathVariable Long id,
            @Valid @RequestBody SutraRequest request
    ) {

        return sutraService.updateSutra(id, request);
    }

    @DeleteMapping("/admin/sutras/{id}")
    public String deleteSutra(
            @PathVariable Long id
    ) {

        return sutraService.deleteSutra(id);
    }
}