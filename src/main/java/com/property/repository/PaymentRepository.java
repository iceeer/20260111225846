package com.property.repository;

import com.property.model.Payment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByPropertyId(Long propertyId);

    Page<Payment> findByPropertyId(Long propertyId, Pageable pageable);

    Page<Payment> findByOwnerId(Long ownerId, Pageable pageable);

    Page<Payment> findByStatus(Payment.PaymentStatus status, Pageable pageable);

    Page<Payment> findByType(Payment.PaymentType type, Pageable pageable);

    @Query("SELECT p FROM Payment p WHERE " +
           "(:paymentNo IS NULL OR p.paymentNo LIKE %:paymentNo%) AND " +
           "(:propertyId IS NULL OR p.propertyId = :propertyId) AND " +
           "(:ownerId IS NULL OR p.ownerId = :ownerId) AND " +
           "(:status IS NULL OR p.status = :status) AND " +
           "(:type IS NULL OR p.type = :type) AND " +
           "(:startDate IS NULL OR p.dueDate >= :startDate) AND " +
           "(:endDate IS NULL OR p.dueDate <= :endDate)")
    Page<Payment> searchPayments(@Param("paymentNo") String paymentNo,
                                  @Param("propertyId") Long propertyId,
                                  @Param("ownerId") Long ownerId,
                                  @Param("status") Payment.PaymentStatus status,
                                  @Param("type") Payment.PaymentType type,
                                  @Param("startDate") LocalDate startDate,
                                  @Param("endDate") LocalDate endDate,
                                  Pageable pageable);

    @Query("SELECT COUNT(p) FROM Payment p WHERE p.status = :status")
    Long countByStatus(@Param("status") Payment.PaymentStatus status);
}
