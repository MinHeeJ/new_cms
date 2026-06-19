package com.example.cms.content;

import com.example.cms.common.audit.*;
import org.springframework.stereotype.Component;

@Component
public class ContentAuditAdapter {
  private final AuditService auditService;
  public ContentAuditAdapter(AuditService auditService) { this.auditService = auditService; }
  public void record(String targetType, String targetId, String action) { auditService.record(targetType, targetId, action, AuditContext.system()); }
}
