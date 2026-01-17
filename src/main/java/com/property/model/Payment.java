package com.property.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@EntityListeners(AuditingEntityListener.class)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paymentNo;

    private Long propertyId;

    private Long ownerId;

    @Enumerated(EnumType.STRING)
    private PaymentType type;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private PaymentStatus status = PaymentStatus.UNPAID;

    private BigDecimal amount;

    @Builder.Default
    private BigDecimal paidAmount = BigDecimal.ZERO;

    private BigDecimal penaltyAmount;

    private LocalDate dueDate;

    private LocalDate paidDate;

    private String paymentMethod;

    private String transactionNo;

    private String remarks;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    public enum PaymentType {
        PROPERTY_FEE, PARKING_FEE, WATER_FEE, ELECTRIC_FEE, MAINTENANCE_FEE, OTHER
    }

    public enum PaymentStatus {
        UNPAID, PAID, OVERDUE, PARTIAL
    }
}
