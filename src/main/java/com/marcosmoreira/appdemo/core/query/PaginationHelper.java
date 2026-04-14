package com.marcosmoreira.appdemo.core.query;

import java.util.Collections;
import java.util.List;

public final class PaginationHelper {

    private PaginationHelper() {
    }

    public static <T> PageResult<T> page(List<T> items, PageRequest request) {
        if (items == null || items.isEmpty()) {
            return new PageResult<>(Collections.emptyList(), request.getPageIndex(), request.getPageSize(), 0);
        }

        int totalItems = items.size();
        int pageSize = request.getPageSize();
        int pageIndex = request.getPageIndex();

        int fromIndex = pageIndex * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, totalItems);

        if (fromIndex >= totalItems) {
            return new PageResult<>(Collections.emptyList(), pageIndex, pageSize, totalItems);
        }

        return new PageResult<>(items.subList(fromIndex, toIndex), pageIndex, pageSize, totalItems);
    }
}
