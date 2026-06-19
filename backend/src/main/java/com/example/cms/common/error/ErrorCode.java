package com.example.cms.common.error;

public enum ErrorCode {
  VALIDATION_ERROR("입력값을 확인해 주세요."),
  FORBIDDEN("접근 권한이 없습니다."),
  NOT_FOUND("대상을 찾을 수 없습니다."),
  CONFLICT("현재 상태에서 처리할 수 없습니다."),
  SYSTEM_ERROR("요청을 처리하지 못했습니다.");
  private final String message;
  ErrorCode(String message) { this.message = message; }
  public String message() { return message; }
}
