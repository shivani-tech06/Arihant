package com.example.arihant.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TirthankaraRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String symbolName;

    @NotBlank
    private String birthplace;

    @NotBlank
    private String nirvanaPlace;

    private String description;
}