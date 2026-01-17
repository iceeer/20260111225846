package com.property.service.impl;

import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.exception.ResourceNotFoundException;
import com.property.exception.ResourceAlreadyExistsException;
import com.property.model.Property;
import com.property.repository.PropertyRepository;
import com.property.service.PropertyService;
import com.property.util.PageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository propertyRepository;

    @Override
    @Transactional
    @CacheEvict(value = "properties", allEntries = true)
    public Property create(Property property) {
        if (propertyRepository.existsByPropertyNo(property.getPropertyNo())) {
            throw new ResourceAlreadyExistsException("Property number already exists");
        }
        Property savedProperty = propertyRepository.save(property);
        log.info("Property created: {}", savedProperty.getPropertyNo());
        return savedProperty;
    }

    @Override
    @Transactional
    @CacheEvict(value = "properties", allEntries = true)
    public Property update(Long id, Property property) {
        Property existingProperty = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        if (!existingProperty.getPropertyNo().equals(property.getPropertyNo()) &&
            propertyRepository.existsByPropertyNo(property.getPropertyNo())) {
            throw new ResourceAlreadyExistsException("Property number already exists");
        }

        existingProperty.setPropertyNo(property.getPropertyNo());
        existingProperty.setBuildingNo(property.getBuildingNo());
        existingProperty.setUnitNo(property.getUnitNo());
        existingProperty.setFloor(property.getFloor());
        existingProperty.setRoomNo(property.getRoomNo());
        existingProperty.setArea(property.getArea());
        existingProperty.setLayout(property.getLayout());
        existingProperty.setType(property.getType());
        existingProperty.setStatus(property.getStatus());
        existingProperty.setOwnerId(property.getOwnerId());
        existingProperty.setMonthlyFee(property.getMonthlyFee());
        existingProperty.setParkingFee(property.getParkingFee());
        existingProperty.setRemarks(property.getRemarks());
        existingProperty.setActive(property.getActive());

        Property updatedProperty = propertyRepository.save(existingProperty);
        log.info("Property updated: {}", updatedProperty.getPropertyNo());
        return updatedProperty;
    }

    @Override
    @Cacheable(value = "properties", key = "#id")
    public Property getById(Long id) {
        return propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));
    }

    @Override
    @Cacheable(value = "properties", key = "#propertyNo")
    public Property getByPropertyNo(String propertyNo) {
        return propertyRepository.findByPropertyNo(propertyNo)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));
    }

    @Override
    public PageResponse<Property> getAll(PageRequest pageRequest) {
        Page<Property> page = propertyRepository.findAll(PageUtil.createPageable(pageRequest));
        return PageResponse.of(page);
    }

    @Override
    public PageResponse<Property> search(String propertyNo, String buildingNo, String status, String type, PageRequest pageRequest) {
        Property.PropertyStatus statusEnum = status != null ? Property.PropertyStatus.valueOf(status) : null;
        Property.PropertyType typeEnum = type != null ? Property.PropertyType.valueOf(type) : null;

        Page<Property> page = propertyRepository.searchProperties(
                propertyNo, buildingNo, statusEnum, typeEnum, PageUtil.createPageable(pageRequest));
        return PageResponse.of(page);
    }

    @Override
    @Transactional
    @CacheEvict(value = "properties", allEntries = true)
    public void delete(Long id) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));
        propertyRepository.delete(property);
        log.info("Property deleted: {}", property.getPropertyNo());
    }
}
