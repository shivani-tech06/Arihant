package com.example.arihant.controller;

import com.example.arihant.dto.TirthankaraRequest;
import com.example.arihant.entity.Tirthankara;
import com.example.arihant.service.TirthankaraService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TirthankaraController {

    private final TirthankaraService tirthankaraService;

    // CREATE
    @PostMapping("/admin/tirthankaras")
    public Tirthankara createTirthankara(

            @Valid
            @RequestBody
            TirthankaraRequest request
    ) {

        return tirthankaraService
                .createTirthankara(request);
    }

    // GET ALL
    @GetMapping("/user/tirthankaras")
    public List<Tirthankara> getAllTirthankaras() {

        return tirthankaraService
                .getAllTirthankaras();
    }

    // GET BY ID
    @GetMapping("/user/tirthankaras/{id}")
    public Tirthankara getTirthankaraById(

            @PathVariable
            Long id
    ) {

        return tirthankaraService
                .getTirthankaraById(id);
    }

    // UPDATE
    @PutMapping("/admin/tirthankaras/{id}")
    public Tirthankara updateTirthankara(

            @PathVariable
            Long id,

            @Valid
            @RequestBody
            TirthankaraRequest request
    ) {

        return tirthankaraService
                .updateTirthankara(id, request);
    }

    // DELETE
    @DeleteMapping("/admin/tirthankaras/{id}")
    public String deleteTirthankara(

            @PathVariable
            Long id
    ) {

        tirthankaraService
                .deleteTirthankara(id);

        return "Tirthankara deleted successfully";
    }
}