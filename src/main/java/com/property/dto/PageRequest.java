package com.property.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageRequest {

    @NotNull(message = "Page number cannot be null")
    @Min(value = 0, message = "Page number must be >= 0")
    private Integer page;

    @NotNull(message = "Page size cannot be null")
    @Min(value = 1, message = "Page size must be >= 1")
    private Integer size;

    private String sortBy;

    private String sortDirection = "ASC";
}
