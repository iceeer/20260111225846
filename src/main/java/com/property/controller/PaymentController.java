package com.property.controller;

import com.property.dto.ApiResponse;
import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.model.Payment;
import com.property.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Tag(name = "Payment Management", description = "Payment management APIs")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Create a new payment", description = "Create a new payment record")
    public ResponseEntity<ApiResponse<Payment>> create(@Valid @RequestBody Payment payment) {
        Payment savedPayment = paymentService.create(payment);
        return ResponseEntity.ok(ApiResponse.success("Payment created successfully", savedPayment));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Update payment", description = "Update payment information")
    public ResponseEntity<ApiResponse<Payment>> update(@PathVariable Long id, @Valid @RequestBody Payment payment) {
        Payment updatedPayment = paymentService.update(id, payment);
        return ResponseEntity.ok(ApiResponse.success("Payment updated successfully", updatedPayment));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get payment by ID", description = "Retrieve payment details by ID")
    public ResponseEntity<ApiResponse<Payment>> getById(@PathVariable Long id) {
        Payment payment = paymentService.getById(id);
        return ResponseEntity.ok(ApiResponse.success(payment));
    }

    @GetMapping
    @Operation(summary = "Get all payments", description = "Retrieve all payments with pagination")
    public ResponseEntity<ApiResponse<PageResponse<Payment>>> getAll(PageRequest pageRequest) {
        PageResponse<Payment> response = paymentService.getAll(pageRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/search")
    @Operation(summary = "Search payments", description = "Search payments with filters")
    public ResponseEntity<ApiResponse<PageResponse<Payment>>> search(
            @RequestParam(required = false) String paymentNo,
            @RequestParam(required = false) Long propertyId,
            @RequestParam(required = false) Long ownerId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            PageRequest pageRequest) {
        PageResponse<Payment> response = paymentService.search(paymentNo, propertyId, ownerId, status, type, startDate, endDate, pageRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/{id}/pay")
    @Operation(summary = "Process payment", description = "Process a payment")
    public ResponseEntity<ApiResponse<Payment>> pay(
            @PathVariable Long id,
            @RequestParam BigDecimal amount,
            @RequestParam String paymentMethod,
            @RequestParam(required = false) String transactionNo) {
        Payment payment = paymentService.pay(id, amount, paymentMethod, transactionNo);
        return ResponseEntity.ok(ApiResponse.success("Payment processed successfully", payment));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Delete payment", description = "Delete payment by ID")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        paymentService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Payment deleted successfully", null));
    }
}
