package com.example.cms.common.audit;

import com.example.cms.common.security.Role;

public record AuditContext(String actorId, Role role, String requestId) {
  public static AuditContext system() { return new AuditContext("system", Role.ADMIN, java.util.UUID.randomUUID().toString()); }
}
