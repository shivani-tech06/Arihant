package com.example.arihant.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LocationRequest {

    @NotBlank
    private String cityName;

    @NotBlank
    private String stateName;

    @NotBlank
    private String pincode;
}