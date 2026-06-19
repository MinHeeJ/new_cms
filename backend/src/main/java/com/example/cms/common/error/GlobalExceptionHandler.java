package com.example.cms.common.error;

import com.example.cms.common.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(BusinessException.class)
  ResponseEntity<ApiResponse<Map<String, String>>> business(BusinessException ex) {
    HttpStatus status = switch (ex.code()) { case FORBIDDEN -> HttpStatus.FORBIDDEN; case NOT_FOUND -> HttpStatus.NOT_FOUND; case CONFLICT -> HttpStatus.CONFLICT; case VALIDATION_ERROR -> HttpStatus.BAD_REQUEST; default -> HttpStatus.INTERNAL_SERVER_ERROR; };
    return ResponseEntity.status(status).body(ApiResponse.fail(ex.getMessage(), Map.of("code", ex.code().name())));
  }
  @ExceptionHandler(MethodArgumentNotValidException.class)
  ResponseEntity<ApiResponse<Map<String, String>>> validation(MethodArgumentNotValidException ex) {
    return ResponseEntity.badRequest().body(ApiResponse.fail(ErrorCode.VALIDATION_ERROR.message(), Map.of("code", ErrorCode.VALIDATION_ERROR.name())));
  }
  @ExceptionHandler(Exception.class)
  ResponseEntity<ApiResponse<Map<String, String>>> system(Exception ex) {
    return ResponseEntity.status(500).body(ApiResponse.fail(ErrorCode.SYSTEM_ERROR.message(), Map.of("code", ErrorCode.SYSTEM_ERROR.name())));
  }
}
