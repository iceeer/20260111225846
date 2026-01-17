package com.property.service.impl;

import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.exception.ResourceNotFoundException;
import com.property.model.Payment;
import com.property.repository.PaymentRepository;
import com.property.service.PaymentService;
import com.property.util.PageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    @Override
    @Transactional
    @CacheEvict(value = "payments", allEntries = true)
    public Payment create(Payment payment) {
        Payment savedPayment = paymentRepository.save(payment);
        log.info("Payment created: {}", savedPayment.getPaymentNo());
        return savedPayment;
    }

    @Override
    @Transactional
    @CacheEvict(value = "payments", allEntries = true)
    public Payment update(Long id, Payment payment) {
        Payment existingPayment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));

        existingPayment.setPaymentNo(payment.getPaymentNo());
        existingPayment.setPropertyId(payment.getPropertyId());
        existingPayment.setOwnerId(payment.getOwnerId());
        existingPayment.setType(payment.getType());
        existingPayment.setStatus(payment.getStatus());
        existingPayment.setAmount(payment.getAmount());
        existingPayment.setPaidAmount(payment.getPaidAmount());
        existingPayment.setPenaltyAmount(payment.getPenaltyAmount());
        existingPayment.setDueDate(payment.getDueDate());
        existingPayment.setPaidDate(payment.getPaidDate());
        existingPayment.setPaymentMethod(payment.getPaymentMethod());
        existingPayment.setTransactionNo(payment.getTransactionNo());
        existingPayment.setRemarks(payment.getRemarks());

        Payment updatedPayment = paymentRepository.save(existingPayment);
        log.info("Payment updated: {}", updatedPayment.getPaymentNo());
        return updatedPayment;
    }

    @Override
    @Cacheable(value = "payments", key = "#id")
    public Payment getById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));
    }

    @Override
    public PageResponse<Payment> getAll(PageRequest pageRequest) {
        Page<Payment> page = paymentRepository.findAll(PageUtil.createPageable(pageRequest));
        return PageResponse.of(page);
    }

    @Override
    public PageResponse<Payment> search(String paymentNo, Long propertyId, Long ownerId, String status, String type, String startDate, String endDate, PageRequest pageRequest) {
        Payment.PaymentStatus statusEnum = status != null ? Payment.PaymentStatus.valueOf(status) : null;
        Payment.PaymentType typeEnum = type != null ? Payment.PaymentType.valueOf(type) : null;
        LocalDate start = startDate != null ? LocalDate.parse(startDate) : null;
        LocalDate end = endDate != null ? LocalDate.parse(endDate) : null;

        Page<Payment> page = paymentRepository.searchPayments(
                paymentNo, propertyId, ownerId, statusEnum, typeEnum, start, end, PageUtil.createPageable(pageRequest));
        return PageResponse.of(page);
    }

    @Override
    @Transactional
    @CacheEvict(value = "payments", allEntries = true)
    public Payment pay(Long id, java.math.BigDecimal amount, String paymentMethod, String transactionNo) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));

        java.math.BigDecimal newPaidAmount = payment.getPaidAmount().add(amount);

        if (newPaidAmount.compareTo(payment.getAmount()) >= 0) {
            payment.setStatus(Payment.PaymentStatus.PAID);
            payment.setPaidDate(LocalDate.now());
        } else {
            payment.setStatus(Payment.PaymentStatus.PARTIAL);
        }

        payment.setPaidAmount(newPaidAmount);
        payment.setPaymentMethod(paymentMethod);
        payment.setTransactionNo(transactionNo);

        Payment updatedPayment = paymentRepository.save(payment);
        log.info("Payment processed: {}", updatedPayment.getPaymentNo());
        return updatedPayment;
    }

    @Override
    @Transactional
    @CacheEvict(value = "payments", allEntries = true)
    public void delete(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));
        paymentRepository.delete(payment);
        log.info("Payment deleted: {}", payment.getPaymentNo());
    }
}
