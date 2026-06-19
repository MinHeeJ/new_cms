package com.example.cms.operations.health;

import com.example.cms.common.response.ApiResponse;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/operations")
public class HealthController {
  private final HealthService healthService;
  public HealthController(HealthService healthService) { this.healthService = healthService; }
  @GetMapping("/health") public ApiResponse<Map<String, Object>> health() { return ApiResponse.ok("상세 상태를 조회했습니다.", healthService.status()); }
}
