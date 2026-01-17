package com.property.repository;

import com.property.model.Property;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {

    Optional<Property> findByPropertyNo(String propertyNo);

    List<Property> findByOwnerId(Long ownerId);

    Page<Property> findByOwnerId(Long ownerId, Pageable pageable);

    Page<Property> findByBuildingNo(String buildingNo, Pageable pageable);

    Page<Property> findByStatus(Property.PropertyStatus status, Pageable pageable);

    Page<Property> findByType(Property.PropertyType type, Pageable pageable);

    @Query("SELECT p FROM Property p WHERE " +
           "(:propertyNo IS NULL OR p.propertyNo LIKE %:propertyNo%) AND " +
           "(:buildingNo IS NULL OR p.buildingNo = :buildingNo) AND " +
           "(:status IS NULL OR p.status = :status) AND " +
           "(:type IS NULL OR p.type = :type)")
    Page<Property> searchProperties(@Param("propertyNo") String propertyNo,
                                     @Param("buildingNo") String buildingNo,
                                     @Param("status") Property.PropertyStatus status,
                                     @Param("type") Property.PropertyType type,
                                     Pageable pageable);

    Boolean existsByPropertyNo(String propertyNo);
}
