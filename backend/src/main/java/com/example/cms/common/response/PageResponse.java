package com.example.cms.common.response;

import java.util.List;

public record PageResponse<T>(List<T> content, int page, int size, long totalElements, int totalPages) {
  public static <T> PageResponse<T> of(List<T> content) { return new PageResponse<>(content, 0, content.size(), content.size(), 1); }
}
