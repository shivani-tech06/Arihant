package com.example.arihant.service;

import com.example.arihant.dto.LocationRequest;
import com.example.arihant.entity.Locations;
import com.example.arihant.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final LocationRepository locationRepository;

    // CREATE
    public Locations createLocation(
            LocationRequest request
    ) {

        Locations location = new Locations();

        location.setCityName(
                request.getCityName()
        );

        location.setStateName(
                request.getStateName()
        );

        location.setPincode(
                request.getPincode()
        );

        return locationRepository.save(
                location
        );
    }

    // GET ALL
    public List<Locations> getAllLocations() {

        return locationRepository.findAll();
    }

    // GET BY ID
    public Locations getLocationById(
            Long id
    ) {

        return locationRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Location not found"
                        )
                );
    }

    // UPDATE
    public Locations updateLocation(
            Long id,
            LocationRequest request
    ) {

        Locations existingLocation =
                getLocationById(id);

        existingLocation.setCityName(
                request.getCityName()
        );

        existingLocation.setStateName(
                request.getStateName()
        );

        existingLocation.setPincode(
                request.getPincode()
        );

        return locationRepository.save(
                existingLocation
        );
    }

    // DELETE
    public void deleteLocation(Long id) {

        Locations location =
                getLocationById(id);

        locationRepository.delete(
                location
        );
    }
}