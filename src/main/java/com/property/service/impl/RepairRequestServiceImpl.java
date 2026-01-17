package com.property.service.impl;

import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.exception.ResourceNotFoundException;
import com.property.model.RepairRequest;
import com.property.repository.RepairRequestRepository;
import com.property.service.RepairRequestService;
import com.property.util.PageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class RepairRequestServiceImpl implements RepairRequestService {

    private final RepairRequestRepository repairRequestRepository;

    @Override
    @Transactional
    @CacheEvict(value = "repairRequests", allEntries = true)
    public RepairRequest create(RepairRequest repairRequest) {
        RepairRequest savedRequest = repairRequestRepository.save(repairRequest);
        log.info("Repair request created: {}", savedRequest.getRequestNo());
        return savedRequest;
    }

    @Override
    @Transactional
    @CacheEvict(value = "repairRequests", allEntries = true)
    public RepairRequest update(Long id, RepairRequest repairRequest) {
        RepairRequest existingRequest = repairRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Repair request not found"));

        existingRequest.setPropertyId(repairRequest.getPropertyId());
        existingRequest.setOwnerId(repairRequest.getOwnerId());
        existingRequest.setContactPhone(repairRequest.getContactPhone());
        existingRequest.setType(repairRequest.getType());
        existingRequest.setTitle(repairRequest.getTitle());
        existingRequest.setDescription(repairRequest.getDescription());
        existingRequest.setPriority(repairRequest.getPriority());
        existingRequest.setImageUrl(repairRequest.getImageUrl());

        RepairRequest updatedRequest = repairRequestRepository.save(existingRequest);
        log.info("Repair request updated: {}", updatedRequest.getRequestNo());
        return updatedRequest;
    }

    @Override
    @Cacheable(value = "repairRequests", key = "#id")
    public RepairRequest getById(Long id) {
        return repairRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Repair request not found"));
    }

    @Override
    public PageResponse<RepairRequest> getAll(PageRequest pageRequest) {
        Page<RepairRequest> page = repairRequestRepository.findAll(PageUtil.createPageable(pageRequest));
        return PageResponse.of(page);
    }

    @Override
    public PageResponse<RepairRequest> search(String requestNo, Long propertyId, Long ownerId, String status, String type, String priority, String startDate, String endDate, PageRequest pageRequest) {
        RepairRequest.RepairStatus statusEnum = status != null ? RepairRequest.RepairStatus.valueOf(status) : null;
        RepairRequest.RepairType typeEnum = type != null ? RepairRequest.RepairType.valueOf(type) : null;
        RepairRequest.Priority priorityEnum = priority != null ? RepairRequest.Priority.valueOf(priority) : null;
        LocalDateTime start = startDate != null ? LocalDateTime.parse(startDate) : null;
        LocalDateTime end = endDate != null ? LocalDateTime.parse(endDate) : null;

        Page<RepairRequest> page = repairRequestRepository.searchRepairRequests(
                requestNo, propertyId, ownerId, statusEnum, typeEnum, priorityEnum, start, end, PageUtil.createPageable(pageRequest));
        return PageResponse.of(page);
    }

    @Override
    @Transactional
    @CacheEvict(value = "repairRequests", allEntries = true)
    public RepairRequest assign(Long id, String assignedTo) {
        RepairRequest request = repairRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Repair request not found"));

        request.setStatus(RepairRequest.RepairStatus.ASSIGNED);
        request.setAssignedTo(assignedTo);

        RepairRequest updatedRequest = repairRequestRepository.save(request);
        log.info("Repair request assigned: {}", updatedRequest.getRequestNo());
        return updatedRequest;
    }

    @Override
    @Transactional
    @CacheEvict(value = "repairRequests", allEntries = true)
    public RepairRequest complete(Long id, String result) {
        RepairRequest request = repairRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Repair request not found"));

        request.setStatus(RepairRequest.RepairStatus.COMPLETED);
        request.setResult(result);
        request.setCompletedTime(LocalDateTime.now());

        RepairRequest updatedRequest = repairRequestRepository.save(request);
        log.info("Repair request completed: {}", updatedRequest.getRequestNo());
        return updatedRequest;
    }

    @Override
    @Transactional
    @CacheEvict(value = "repairRequests", allEntries = true)
    public RepairRequest cancel(Long id) {
        RepairRequest request = repairRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Repair request not found"));

        request.setStatus(RepairRequest.RepairStatus.CANCELLED);

        RepairRequest updatedRequest = repairRequestRepository.save(request);
        log.info("Repair request cancelled: {}", updatedRequest.getRequestNo());
        return updatedRequest;
    }

    @Override
    @Transactional
    @CacheEvict(value = "repairRequests", allEntries = true)
    public void delete(Long id) {
        RepairRequest request = repairRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Repair request not found"));
        repairRequestRepository.delete(request);
        log.info("Repair request deleted: {}", request.getRequestNo());
    }
}
