package com.example.arihant.controller;

import com.example.arihant.dto.TempleRequest;
import com.example.arihant.entity.Temple;
import com.example.arihant.service.TempleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TempleController {

    private final TempleService templeService;

    // CREATE
    @PostMapping("/admin/temples")
    public Temple createTemple(

            @Valid
            @RequestBody
            TempleRequest request
    ) {

        return templeService
                .createTemple(request);
    }

    // GET ALL
    @GetMapping("/user/temples")
    public List<Temple> getAllTemples() {

        return templeService
                .getAllTemples();
    }

    // GET BY ID
    @GetMapping("/user/temples/{id}")
    public Temple getTempleById(

            @PathVariable
            Long id
    ) {

        return templeService
                .getTempleById(id);
    }

    // UPDATE
    @PutMapping("/admin/temples/{id}")
    public Temple updateTemple(

            @PathVariable
            Long id,

            @Valid
            @RequestBody
            TempleRequest request
    ) {

        return templeService
                .updateTemple(id, request);
    }

    // DELETE
    @DeleteMapping("/admin/temples/{id}")
    public String deleteTemple(

            @PathVariable
            Long id
    ) {

        templeService.deleteTemple(id);

        return "Temple deleted successfully";
    }
}