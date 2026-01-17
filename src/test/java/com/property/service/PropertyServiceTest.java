package com.property.service;

import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.exception.ResourceNotFoundException;
import com.property.model.Property;
import com.property.repository.PropertyRepository;
import com.property.service.impl.PropertyServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PropertyServiceTest {

    @Mock
    private PropertyRepository propertyRepository;

    @InjectMocks
    private PropertyServiceImpl propertyService;

    private Property property;
    private Property updateProperty;

    @BeforeEach
    void setUp() {
        property = Property.builder()
                .id(1L)
                .propertyNo("P001")
                .buildingNo("A")
                .unitNo("101")
                .floor("1")
                .roomNo("01")
                .area(new BigDecimal("100.00"))
                .layout("2室1厅")
                .type(Property.PropertyType.RESIDENTIAL)
                .status(Property.PropertyStatus.VACANT)
                .monthlyFee(new BigDecimal("200.00"))
                .active(true)
                .build();

        updateProperty = Property.builder()
                .propertyNo("P001")
                .buildingNo("B")
                .unitNo("102")
                .floor("2")
                .roomNo("02")
                .area(new BigDecimal("120.00"))
                .layout("3室1厅")
                .type(Property.PropertyType.RESIDENTIAL)
                .status(Property.PropertyStatus.OCCUPIED)
                .monthlyFee(new BigDecimal("250.00"))
                .active(true)
                .build();
    }

    @Test
    void testCreate_Success() {
        when(propertyRepository.existsByPropertyNo(anyString())).thenReturn(false);
        when(propertyRepository.save(any(Property.class))).thenReturn(property);

        Property result = propertyService.create(property);

        assertNotNull(result);
        assertEquals("P001", result.getPropertyNo());
        verify(propertyRepository, times(1)).save(any(Property.class));
    }

    @Test
    void testUpdate_Success() {
        when(propertyRepository.findById(anyLong())).thenReturn(Optional.of(property));
        when(propertyRepository.save(any(Property.class))).thenReturn(property);

        Property result = propertyService.update(1L, updateProperty);

        assertNotNull(result);
        verify(propertyRepository, times(1)).save(any(Property.class));
    }

    @Test
    void testUpdate_NotFound() {
        when(propertyRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> propertyService.update(1L, updateProperty));
        verify(propertyRepository, never()).save(any(Property.class));
    }

    @Test
    void testGetById_Success() {
        when(propertyRepository.findById(anyLong())).thenReturn(Optional.of(property));

        Property result = propertyService.getById(1L);

        assertNotNull(result);
        assertEquals("P001", result.getPropertyNo());
    }

    @Test
    void testGetById_NotFound() {
        when(propertyRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> propertyService.getById(1L));
    }

    @Test
    void testGetAll_Success() {
        List<Property> properties = Arrays.asList(property);
        Page<Property> page = new PageImpl<>(properties);
        when(propertyRepository.findAll(any(Pageable.class))).thenReturn(page);

        PageRequest pageRequest = new PageRequest();
        pageRequest.setPage(0);
        pageRequest.setSize(10);

        PageResponse<Property> result = propertyService.getAll(pageRequest);

        assertNotNull(result);
        assertEquals(1, result.getContent().size());
    }
}
