package com.property.repository;

import com.property.model.RepairRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RepairRequestRepository extends JpaRepository<RepairRequest, Long> {

    List<RepairRequest> findByPropertyId(Long propertyId);

    Page<RepairRequest> findByPropertyId(Long propertyId, Pageable pageable);

    Page<RepairRequest> findByOwnerId(Long ownerId, Pageable pageable);

    Page<RepairRequest> findByStatus(RepairRequest.RepairStatus status, Pageable pageable);

    Page<RepairRequest> findByAssignedTo(String assignedTo, Pageable pageable);

    @Query("SELECT r FROM RepairRequest r WHERE " +
           "(:requestNo IS NULL OR r.requestNo LIKE %:requestNo%) AND " +
           "(:propertyId IS NULL OR r.propertyId = :propertyId) AND " +
           "(:ownerId IS NULL OR r.ownerId = :ownerId) AND " +
           "(:status IS NULL OR r.status = :status) AND " +
           "(:type IS NULL OR r.type = :type) AND " +
           "(:priority IS NULL OR r.priority = :priority) AND " +
           "(:startDate IS NULL OR r.createdAt >= :startDate) AND " +
           "(:endDate IS NULL OR r.createdAt <= :endDate)")
    Page<RepairRequest> searchRepairRequests(@Param("requestNo") String requestNo,
                                               @Param("propertyId") Long propertyId,
                                               @Param("ownerId") Long ownerId,
                                               @Param("status") RepairRequest.RepairStatus status,
                                               @Param("type") RepairRequest.RepairType type,
                                               @Param("priority") RepairRequest.Priority priority,
                                               @Param("startDate") LocalDateTime startDate,
                                               @Param("endDate") LocalDateTime endDate,
                                               Pageable pageable);

    @Query("SELECT COUNT(r) FROM RepairRequest r WHERE r.status = :status")
    Long countByStatus(@Param("status") RepairRequest.RepairStatus status);
}
