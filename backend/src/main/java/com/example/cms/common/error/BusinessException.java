package com.example.cms.common.error;

public class BusinessException extends RuntimeException {
  private final ErrorCode code;
  public BusinessException(ErrorCode code) { super(code.message()); this.code = code; }
  public BusinessException(ErrorCode code, String message) { super(message); this.code = code; }
  public ErrorCode code() { return code; }
}
