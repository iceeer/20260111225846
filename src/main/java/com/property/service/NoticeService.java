package com.property.service;

import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.model.Notice;

import java.util.List;

public interface NoticeService {
    Notice create(Notice notice);
    Notice update(Long id, Notice notice);
    Notice getById(Long id);
    PageResponse<Notice> getAll(PageRequest pageRequest);
    List<Notice> getActiveNotices();
    PageResponse<Notice> search(String title, String status, String type, PageRequest pageRequest);
    void delete(Long id);
}
