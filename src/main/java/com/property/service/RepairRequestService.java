package com.property.service;

import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.model.RepairRequest;

public interface RepairRequestService {
    RepairRequest create(RepairRequest repairRequest);
    RepairRequest update(Long id, RepairRequest repairRequest);
    RepairRequest getById(Long id);
    PageResponse<RepairRequest> getAll(PageRequest pageRequest);
    PageResponse<RepairRequest> search(String requestNo, Long propertyId, Long ownerId, String status, String type, String priority, String startDate, String endDate, PageRequest pageRequest);
    RepairRequest assign(Long id, String assignedTo);
    RepairRequest complete(Long id, String result);
    RepairRequest cancel(Long id);
    void delete(Long id);
}
