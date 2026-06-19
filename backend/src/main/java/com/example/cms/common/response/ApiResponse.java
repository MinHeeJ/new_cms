package com.example.cms.common.response;

public record ApiResponse<T>(boolean success, String message, T data, String traceId) {
  public static <T> ApiResponse<T> ok(String message, T data) { return new ApiResponse<>(true, message, data, TraceIds.current()); }
  public static ApiResponse<Void> ok(String message) { return new ApiResponse<>(true, message, null, TraceIds.current()); }
  public static <T> ApiResponse<T> fail(String message, T error) { return new ApiResponse<>(false, message, error, TraceIds.current()); }
}
final class TraceIds { static String current() { return java.util.UUID.randomUUID().toString(); } }
