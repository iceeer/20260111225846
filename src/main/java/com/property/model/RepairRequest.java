package com.property.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "repair_requests")
@EntityListeners(AuditingEntityListener.class)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RepairRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requestNo;

    private Long propertyId;

    private Long ownerId;

    private String contactPhone;

    @Enumerated(EnumType.STRING)
    private RepairType type;

    private String title;

    @Column(length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Priority priority = Priority.NORMAL;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private RepairStatus status = RepairStatus.PENDING;

    private String assignedTo;

    private LocalDateTime scheduledTime;

    private LocalDateTime completedTime;

    @Column(length = 1000)
    private String result;

    private String imageUrl;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    public enum RepairType {
        PLUMBING, ELECTRICAL, APPLIANCE, STRUCTURAL, OTHER
    }

    public enum Priority {
        LOW, NORMAL, HIGH, URGENT
    }

    public enum RepairStatus {
        PENDING, ASSIGNED, IN_PROGRESS, COMPLETED, CANCELLED, CLOSED
    }
}
