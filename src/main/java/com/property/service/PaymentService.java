package com.property.service;

import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.model.Payment;

import java.math.BigDecimal;

public interface PaymentService {
    Payment create(Payment payment);
    Payment update(Long id, Payment payment);
    Payment getById(Long id);
    PageResponse<Payment> getAll(PageRequest pageRequest);
    PageResponse<Payment> search(String paymentNo, Long propertyId, Long ownerId, String status, String type, String startDate, String endDate, PageRequest pageRequest);
    Payment pay(Long id, BigDecimal amount, String paymentMethod, String transactionNo);
    void delete(Long id);
}
