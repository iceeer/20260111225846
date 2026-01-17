package com.property.repository;

import com.property.model.Notice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NoticeRepository extends JpaRepository<Notice, Long> {

    @Query("SELECT n FROM Notice n WHERE n.status = 'PUBLISHED' AND n.active = true " +
           "AND (n.expiryTime IS NULL OR n.expiryTime > :now) " +
           "ORDER BY n.publishTime DESC")
    List<Notice> findActiveNotices(@Param("now") LocalDateTime now);

    Page<Notice> findByStatus(Notice.NoticeStatus status, Pageable pageable);

    Page<Notice> findByType(Notice.NoticeType type, Pageable pageable);

    @Query("SELECT n FROM Notice n WHERE " +
           "(:title IS NULL OR n.title LIKE %:title%) AND " +
           "(:status IS NULL OR n.status = :status) AND " +
           "(:type IS NULL OR n.type = :type)")
    Page<Notice> searchNotices(@Param("title") String title,
                               @Param("status") Notice.NoticeStatus status,
                               @Param("type") Notice.NoticeType type,
                               Pageable pageable);
}
