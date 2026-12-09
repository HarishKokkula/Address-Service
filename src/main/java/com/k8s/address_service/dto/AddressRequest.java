package com.k8s.address_service.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

public record AddressRequest(@NotNull Long studentId, @NotBlank String city, @NotBlank String state,
                             @NotBlank String country, @NotBlank String pincode) {
}
