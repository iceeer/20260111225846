package com.property.util;

import com.property.dto.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

public class PageUtil {

    public static Pageable createPageable(PageRequest pageRequest) {
        int page = pageRequest.getPage() != null ? pageRequest.getPage() : 0;
        int size = pageRequest.getSize() != null ? pageRequest.getSize() : 10;

        Sort sort = createSort(pageRequest.getSortBy(), pageRequest.getSortDirection());

        return org.springframework.data.domain.PageRequest.of(page, size, sort);
    }

    public static Pageable createPageable(int page, int size, String sortBy, String sortDirection) {
        Sort sort = createSort(sortBy, sortDirection);
        return org.springframework.data.domain.PageRequest.of(page, size, sort);
    }

    private static Sort createSort(String sortBy, String sortDirection) {
        if (sortBy == null || sortBy.isEmpty()) {
            return Sort.unsorted();
        }

        Sort.Direction direction = Sort.Direction.ASC;
        if (sortDirection != null && sortDirection.equalsIgnoreCase("DESC")) {
            direction = Sort.Direction.DESC;
        }

        return Sort.by(direction, sortBy);
    }

    public static <T> Page<T> createPage(List<T> content, Pageable pageable, long total) {
        return new org.springframework.data.domain.PageImpl<>(content, pageable, total);
    }
}
