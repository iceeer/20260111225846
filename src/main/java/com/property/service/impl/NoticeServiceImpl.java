package com.property.service.impl;

import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.exception.ResourceNotFoundException;
import com.property.model.Notice;
import com.property.repository.NoticeRepository;
import com.property.service.NoticeService;
import com.property.util.PageUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class NoticeServiceImpl implements NoticeService {

    private final NoticeRepository noticeRepository;

    @Override
    @Transactional
    @CacheEvict(value = "notices", allEntries = true)
    public Notice create(Notice notice) {
        Notice savedNotice = noticeRepository.save(notice);
        log.info("Notice created: {}", savedNotice.getTitle());
        return savedNotice;
    }

    @Override
    @Transactional
    @CacheEvict(value = "notices", allEntries = true)
    public Notice update(Long id, Notice notice) {
        Notice existingNotice = noticeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notice not found"));

        existingNotice.setTitle(notice.getTitle());
        existingNotice.setContent(notice.getContent());
        existingNotice.setType(notice.getType());
        existingNotice.setStatus(notice.getStatus());
        existingNotice.setExpiryTime(notice.getExpiryTime());
        existingNotice.setAttachments(notice.getAttachments());
        existingNotice.setActive(notice.getActive());

        if (notice.getStatus() == Notice.NoticeStatus.PUBLISHED && existingNotice.getPublishTime() == null) {
            existingNotice.setPublishTime(LocalDateTime.now());
        }

        Notice updatedNotice = noticeRepository.save(existingNotice);
        log.info("Notice updated: {}", updatedNotice.getTitle());
        return updatedNotice;
    }

    @Override
    @Cacheable(value = "notices", key = "#id")
    public Notice getById(Long id) {
        return noticeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notice not found"));
    }

    @Override
    public PageResponse<Notice> getAll(PageRequest pageRequest) {
        Page<Notice> page = noticeRepository.findAll(PageUtil.createPageable(pageRequest));
        return PageResponse.of(page);
    }

    @Override
    @Cacheable(value = "activeNotices")
    public List<Notice> getActiveNotices() {
        return noticeRepository.findActiveNotices(LocalDateTime.now());
    }

    @Override
    public PageResponse<Notice> search(String title, String status, String type, PageRequest pageRequest) {
        Notice.NoticeStatus statusEnum = status != null ? Notice.NoticeStatus.valueOf(status) : null;
        Notice.NoticeType typeEnum = type != null ? Notice.NoticeType.valueOf(type) : null;

        Page<Notice> page = noticeRepository.searchNotices(title, statusEnum, typeEnum, PageUtil.createPageable(pageRequest));
        return PageResponse.of(page);
    }

    @Override
    @Transactional
    @CacheEvict(value = "notices", allEntries = true)
    public void delete(Long id) {
        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notice not found"));
        noticeRepository.delete(notice);
        log.info("Notice deleted: {}", notice.getTitle());
    }
}
