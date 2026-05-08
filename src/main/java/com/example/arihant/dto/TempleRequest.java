package com.example.arihant.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TempleRequest {

    @NotBlank
    private String templeName;

    @NotNull
    private Long locationId;

    @NotNull
    private Long tirthankaraId;

    private String description;
}