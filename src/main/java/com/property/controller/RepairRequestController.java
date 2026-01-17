package com.property.controller;

import com.property.dto.ApiResponse;
import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.model.RepairRequest;
import com.property.service.RepairRequestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/repairs")
@RequiredArgsConstructor
@Tag(name = "Repair Request Management", description = "Repair request management APIs")
public class RepairRequestController {

    private final RepairRequestService repairRequestService;

    @PostMapping
    @Operation(summary = "Create a new repair request", description = "Create a new repair request")
    public ResponseEntity<ApiResponse<RepairRequest>> create(@Valid @RequestBody RepairRequest repairRequest) {
        RepairRequest savedRequest = repairRequestService.create(repairRequest);
        return ResponseEntity.ok(ApiResponse.success("Repair request created successfully", savedRequest));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Update repair request", description = "Update repair request information")
    public ResponseEntity<ApiResponse<RepairRequest>> update(@PathVariable Long id, @Valid @RequestBody RepairRequest repairRequest) {
        RepairRequest updatedRequest = repairRequestService.update(id, repairRequest);
        return ResponseEntity.ok(ApiResponse.success("Repair request updated successfully", updatedRequest));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get repair request by ID", description = "Retrieve repair request details by ID")
    public ResponseEntity<ApiResponse<RepairRequest>> getById(@PathVariable Long id) {
        RepairRequest request = repairRequestService.getById(id);
        return ResponseEntity.ok(ApiResponse.success(request));
    }

    @GetMapping
    @Operation(summary = "Get all repair requests", description = "Retrieve all repair requests with pagination")
    public ResponseEntity<ApiResponse<PageResponse<RepairRequest>>> getAll(PageRequest pageRequest) {
        PageResponse<RepairRequest> response = repairRequestService.getAll(pageRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/search")
    @Operation(summary = "Search repair requests", description = "Search repair requests with filters")
    public ResponseEntity<ApiResponse<PageResponse<RepairRequest>>> search(
            @RequestParam(required = false) String requestNo,
            @RequestParam(required = false) Long propertyId,
            @RequestParam(required = false) Long ownerId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            PageRequest pageRequest) {
        PageResponse<RepairRequest> response = repairRequestService.search(requestNo, propertyId, ownerId, status, type, priority, startDate, endDate, pageRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/{id}/assign")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Assign repair request", description = "Assign repair request to a person")
    public ResponseEntity<ApiResponse<RepairRequest>> assign(@PathVariable Long id, @RequestParam String assignedTo) {
        RepairRequest request = repairRequestService.assign(id, assignedTo);
        return ResponseEntity.ok(ApiResponse.success("Repair request assigned successfully", request));
    }

    @PostMapping("/{id}/complete")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Complete repair request", description = "Mark repair request as completed")
    public ResponseEntity<ApiResponse<RepairRequest>> complete(@PathVariable Long id, @RequestParam String result) {
        RepairRequest request = repairRequestService.complete(id, result);
        return ResponseEntity.ok(ApiResponse.success("Repair request completed successfully", request));
    }

    @PostMapping("/{id}/cancel")
    @Operation(summary = "Cancel repair request", description = "Cancel repair request")
    public ResponseEntity<ApiResponse<RepairRequest>> cancel(@PathVariable Long id) {
        RepairRequest request = repairRequestService.cancel(id);
        return ResponseEntity.ok(ApiResponse.success("Repair request cancelled successfully", request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Delete repair request", description = "Delete repair request by ID")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        repairRequestService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Repair request deleted successfully", null));
    }
}
