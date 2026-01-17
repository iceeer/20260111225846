package com.property.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "properties")
@EntityListeners(AuditingEntityListener.class)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String propertyNo;

    private String buildingNo;

    private String unitNo;

    private String floor;

    private String roomNo;

    private BigDecimal area;

    private String layout;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private PropertyType type = PropertyType.RESIDENTIAL;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private PropertyStatus status = PropertyStatus.VACANT;

    private Long ownerId;

    @Column(nullable = false)
    @Builder.Default
    private BigDecimal monthlyFee = BigDecimal.ZERO;

    private BigDecimal parkingFee;

    private String remarks;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    @Builder.Default
    private Boolean active = true;

    public enum PropertyType {
        RESIDENTIAL, COMMERCIAL, OFFICE, PARKING, STORAGE
    }

    public enum PropertyStatus {
        VACANT, OCCUPIED, RENTED, MAINTENANCE
    }
}
