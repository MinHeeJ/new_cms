package com.example.cms.content.document;

import com.example.cms.common.response.ApiResponse;
import com.example.cms.content.markdown.MarkdownRenderService;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/admin")
public class AdminDocumentController {
  private final DocumentService service; private final MarkdownRenderService markdown;
  public AdminDocumentController(DocumentService service, MarkdownRenderService markdown) { this.service = service; this.markdown = markdown; }
  public record DocumentRequest(UUID folderId, String title, String markdownBody, int displayOrder) {}
  public record PreviewRequest(String markdown) {}
  @PostMapping("/documents") public ApiResponse<Document> create(@RequestBody DocumentRequest r) { return ApiResponse.ok("문서를 저장했습니다.", service.create(r.folderId(), r.title(), r.markdownBody(), r.displayOrder())); }
  @PutMapping("/documents/{documentId}") public ApiResponse<Document> update(@PathVariable UUID documentId, @RequestBody DocumentRequest r) { return ApiResponse.ok("문서를 수정했습니다.", service.update(documentId, r.folderId(), r.title(), r.markdownBody(), r.displayOrder())); }
  @PostMapping("/documents/{documentId}/review") public ApiResponse<Document> review(@PathVariable UUID documentId) { return ApiResponse.ok("검토 완료 처리했습니다.", service.review(documentId)); }
  @PostMapping("/documents/{documentId}/publish") public ApiResponse<Document> publish(@PathVariable UUID documentId) { return ApiResponse.ok("문서를 발행했습니다.", service.publish(documentId)); }
  @PostMapping("/documents/{documentId}/unpublish") public ApiResponse<Document> unpublish(@PathVariable UUID documentId) { return ApiResponse.ok("게시를 중단했습니다.", service.unpublish(documentId)); }
  @DeleteMapping("/documents/{documentId}") public ApiResponse<Void> delete(@PathVariable UUID documentId) { service.delete(documentId); return ApiResponse.ok("문서를 삭제했습니다."); }
  @PatchMapping("/documents/reorder") public ApiResponse<Void> reorder() { return ApiResponse.ok("문서 순서를 저장했습니다."); }
  @PostMapping("/markdown/preview") public ApiResponse<Map<String,String>> preview(@RequestBody PreviewRequest r) { return ApiResponse.ok("미리보기를 생성했습니다.", Map.of("html", markdown.render(r.markdown()))); }
  @GetMapping("/documents") public ApiResponse<List<Document>> list() { return ApiResponse.ok("문서 목록을 조회했습니다.", service.list()); }
}
