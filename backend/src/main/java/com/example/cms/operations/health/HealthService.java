package com.example.cms.operations.health;

import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class HealthService {
  public Map<String, Object> status() {
    return Map.of("status", "UP", "checkedAt", Instant.now().toString(), "dependencies", List.of(
      Map.of("name", "application", "status", "UP"),
      Map.of("name", "database", "status", "NOT_CONFIGURED"),
      Map.of("name", "file-storage", "status", "READY")
    ));
  }
}
