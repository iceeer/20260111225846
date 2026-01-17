package com.property.service;

import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.model.Property;

public interface PropertyService {
    Property create(Property property);
    Property update(Long id, Property property);
    Property getById(Long id);
    Property getByPropertyNo(String propertyNo);
    PageResponse<Property> getAll(PageRequest pageRequest);
    PageResponse<Property> search(String propertyNo, String buildingNo, String status, String type, PageRequest pageRequest);
    void delete(Long id);
}
