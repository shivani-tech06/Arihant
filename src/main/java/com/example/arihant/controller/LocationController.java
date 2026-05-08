package com.example.arihant.controller;

import com.example.arihant.dto.LocationRequest;
import com.example.arihant.entity.Locations;
import com.example.arihant.service.LocationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

    // CREATE
    @PostMapping("/admin/locations")
    public Locations createLocation(

            @Valid
            @RequestBody
            LocationRequest request
    ) {

        return locationService
                .createLocation(request);
    }

    // GET ALL
    @GetMapping("/user/locations")
    public List<Locations> getAllLocations() {

        return locationService
                .getAllLocations();
    }

    // GET BY ID
    @GetMapping("/user/locations/{id}")
    public Locations getLocationById(

            @PathVariable
            Long id
    ) {

        return locationService
                .getLocationById(id);
    }

    // UPDATE
    @PutMapping("/admin/locations/{id}")
    public Locations updateLocation(

            @PathVariable
            Long id,

            @Valid
            @RequestBody
            LocationRequest request
    ) {

        return locationService
                .updateLocation(id, request);
    }

    // DELETE
    @DeleteMapping("/admin/locations/{id}")
    public String deleteLocation(

            @PathVariable
            Long id
    ) {

        locationService.deleteLocation(id);

        return "Location deleted successfully";
    }
}