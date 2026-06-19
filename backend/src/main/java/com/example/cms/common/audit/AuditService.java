package com.example.cms.common.audit;

import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class AuditService {
  private final List<String> events = new ArrayList<>();
  public void record(String targetType, String targetId, String action, AuditContext context) {
    events.add(Instant.now() + " " + action + " " + targetType + ":" + targetId + " by " + context.actorId());
  }
  public List<String> events() { return List.copyOf(events); }
}
