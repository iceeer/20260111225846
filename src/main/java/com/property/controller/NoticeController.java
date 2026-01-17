package com.property.controller;

import com.property.dto.ApiResponse;
import com.property.dto.PageRequest;
import com.property.dto.PageResponse;
import com.property.model.Notice;
import com.property.service.NoticeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notices")
@RequiredArgsConstructor
@Tag(name = "Notice Management", description = "Notice management APIs")
public class NoticeController {

    private final NoticeService noticeService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Create a new notice", description = "Create a new notice")
    public ResponseEntity<ApiResponse<Notice>> create(@Valid @RequestBody Notice notice) {
        Notice savedNotice = noticeService.create(notice);
        return ResponseEntity.ok(ApiResponse.success("Notice created successfully", savedNotice));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Update notice", description = "Update notice information")
    public ResponseEntity<ApiResponse<Notice>> update(@PathVariable Long id, @Valid @RequestBody Notice notice) {
        Notice updatedNotice = noticeService.update(id, notice);
        return ResponseEntity.ok(ApiResponse.success("Notice updated successfully", updatedNotice));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get notice by ID", description = "Retrieve notice details by ID")
    public ResponseEntity<ApiResponse<Notice>> getById(@PathVariable Long id) {
        Notice notice = noticeService.getById(id);
        return ResponseEntity.ok(ApiResponse.success(notice));
    }

    @GetMapping
    @Operation(summary = "Get all notices", description = "Retrieve all notices with pagination")
    public ResponseEntity<ApiResponse<PageResponse<Notice>>> getAll(PageRequest pageRequest) {
        PageResponse<Notice> response = noticeService.getAll(pageRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/active")
    @Operation(summary = "Get active notices", description = "Retrieve all published and active notices")
    public ResponseEntity<ApiResponse<List<Notice>>> getActiveNotices() {
        List<Notice> notices = noticeService.getActiveNotices();
        return ResponseEntity.ok(ApiResponse.success(notices));
    }

    @GetMapping("/search")
    @Operation(summary = "Search notices", description = "Search notices with filters")
    public ResponseEntity<ApiResponse<PageResponse<Notice>>> search(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String type,
            PageRequest pageRequest) {
        PageResponse<Notice> response = noticeService.search(title, status, type, pageRequest);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    @Operation(summary = "Delete notice", description = "Delete notice by ID")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        noticeService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Notice deleted successfully", null));
    }
}
