package com.property.controller;

import com.property.dto.ApiResponse;
import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.model.Property;
import com.property.service.PropertyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/properties")
@RequiredArgsConstructor
@Tag(name = "Property Management", description = "Property management APIs")
public class PropertyController {

    private final PropertyService propertyService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Create a new property", description = "Create a new property record")
    public ResponseEntity<ApiResponse<Property>> create(@Valid @RequestBody Property property) {
        Property savedProperty = propertyService.create(property);
        return ResponseEntity.ok(ApiResponse.success("Property created successfully", savedProperty));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Update property", description = "Update property information")
    public ResponseEntity<ApiResponse<Property>> update(@PathVariable Long id, @Valid @RequestBody Property property) {
        Property updatedProperty = propertyService.update(id, property);
        return ResponseEntity.ok(ApiResponse.success("Property updated successfully", updatedProperty));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get property by ID", description = "Retrieve property details by ID")
    public ResponseEntity<ApiResponse<Property>> getById(@PathVariable Long id) {
        Property property = propertyService.getById(id);
        return ResponseEntity.ok(ApiResponse.success(property));
    }

    @GetMapping("/no/{propertyNo}")
    @Operation(summary = "Get property by number", description = "Retrieve property details by property number")
    public ResponseEntity<ApiResponse<Property>> getByPropertyNo(@PathVariable String propertyNo) {
        Property property = propertyService.getByPropertyNo(propertyNo);
        return ResponseEntity.ok(ApiResponse.success(property));
    }

    @GetMapping
    @Operation(summary = "Get all properties", description = "Retrieve all properties with pagination")
    public ResponseEntity<ApiResponse<PageResponse<Property>>> getAll(PageRequest pageRequest) {
        PageResponse<Property> response = propertyService.getAll(pageRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/search")
    @Operation(summary = "Search properties", description = "Search properties with filters")
    public ResponseEntity<ApiResponse<PageResponse<Property>>> search(
            @RequestParam(required = false) String propertyNo,
            @RequestParam(required = false) String buildingNo,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String type,
            PageRequest pageRequest) {
        PageResponse<Property> response = propertyService.search(propertyNo, buildingNo, status, type, pageRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Delete property", description = "Delete property by ID")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        propertyService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Property deleted successfully", null));
    }
}
