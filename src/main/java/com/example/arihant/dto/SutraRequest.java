package com.example.arihant.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SutraRequest {

    @NotBlank(message = "Sutra name is required")
    private String sutraName;

    @NotBlank(message = "Description is required")
    private String description;
}