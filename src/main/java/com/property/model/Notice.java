package com.property.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "notices")
@EntityListeners(AuditingEntityListener.class)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    private NoticeType type;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private NoticeStatus status = NoticeStatus.DRAFT;

    private Long createdBy;

    private LocalDateTime publishTime;

    private LocalDateTime expiryTime;

    @Column(length = 500)
    private String attachments;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    @Builder.Default
    private Boolean active = true;

    public enum NoticeType {
        ANNOUNCEMENT, MAINTENANCE, EMERGENCY, ACTIVITY, OTHER
    }

    public enum NoticeStatus {
        DRAFT, PUBLISHED, EXPIRED, WITHDRAWN
    }
}
