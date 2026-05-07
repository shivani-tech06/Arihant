package com.example.arihant.service;

import com.example.arihant.dto.SutraRequest;
import com.example.arihant.entity.Sutra;
import com.example.arihant.repository.SutraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SutraService {

    private final SutraRepository sutraRepository;

    public Sutra createSutra(SutraRequest request) {

        Sutra sutra = Sutra.builder()
                .sutraName(request.getSutraName())
                .description(request.getDescription())
                .build();

        return sutraRepository.save(sutra);
    }

    public List<Sutra> getAllSutras() {

        return sutraRepository.findAll();
    }

    public Sutra getSutraById(Long id) {

        return sutraRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Sutra not found"));
    }

    public Sutra updateSutra(Long id, SutraRequest request) {

        Sutra sutra = getSutraById(id);

        sutra.setSutraName(request.getSutraName());
        sutra.setDescription(request.getDescription());

        return sutraRepository.save(sutra);
    }

    public String deleteSutra(Long id) {

        Sutra sutra = getSutraById(id);

        sutraRepository.delete(sutra);

        return "Sutra deleted successfully";
    }
}