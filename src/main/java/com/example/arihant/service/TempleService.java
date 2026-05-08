package com.example.arihant.service;

import com.example.arihant.dto.TempleRequest;
import com.example.arihant.entity.Locations;
import com.example.arihant.entity.Temple;
import com.example.arihant.entity.Tirthankara;
import com.example.arihant.repository.LocationRepository;
import com.example.arihant.repository.TempleRepository;
import com.example.arihant.repository.TirthankaraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TempleService {

    private final TempleRepository templeRepository;

    private final LocationRepository locationRepository;

    private final TirthankaraRepository tirthankaraRepository;

    // CREATE
    public Temple createTemple(
            TempleRequest request
    ) {

        // Fetch Location
        Locations location =
                locationRepository
                        .findById(request.getLocationId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Location not found"
                                )
                        );

        // Fetch Tirthankara
        Tirthankara tirthankara =
                tirthankaraRepository
                        .findById(request.getTirthankaraId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Tirthankara not found"
                                )
                        );

        // Create Temple
        Temple temple = new Temple();

        temple.setTempleName(
                request.getTempleName()
        );

        temple.setDescription(
                request.getDescription()
        );

        // Set Relationships
        temple.setLocation(location);

        temple.setTirthankara(tirthankara);

        return templeRepository.save(temple);
    }

    // GET ALL
    public List<Temple> getAllTemples() {

        return templeRepository.findAll();
    }

    // GET BY ID
    public Temple getTempleById(Long id) {

        return templeRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Temple not found"
                        )
                );
    }

    // UPDATE
    public Temple updateTemple(
            Long id,
            TempleRequest request
    ) {

        Temple existingTemple =
                getTempleById(id);

        // Fetch Location
        Locations location =
                locationRepository
                        .findById(request.getLocationId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Location not found"
                                )
                        );

        // Fetch Tirthankara
        Tirthankara tirthankara =
                tirthankaraRepository
                        .findById(request.getTirthankaraId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Tirthankara not found"
                                )
                        );

        existingTemple.setTempleName(
                request.getTempleName()
        );

        existingTemple.setDescription(
                request.getDescription()
        );

        existingTemple.setLocation(location);

        existingTemple.setTirthankara(tirthankara);

        return templeRepository.save(existingTemple);
    }

    // DELETE
    public void deleteTemple(Long id) {

        Temple temple = getTempleById(id);

        templeRepository.delete(temple);
    }
}