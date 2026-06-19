package com.example.cms.content.pdf;

import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class PdfImportService {
  public Map<String, Object> describeSupport(String filename) {
    boolean pdf = filename != null && filename.toLowerCase().endsWith(".pdf");
    return Map.of("supported", pdf, "message", pdf ? "텍스트 기반 PDF 변환을 지원합니다. 암호화/손상/스캔 PDF는 제한됩니다." : "PDF 파일만 변환할 수 있습니다.");
  }
}
