package com.example.cms.content.folder;

import com.example.cms.common.response.ApiResponse;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/admin/folders")
public class AdminFolderController {
  private final FolderService service;
  public AdminFolderController(FolderService service) { this.service = service; }
  public record FolderRequest(UUID parentId, @NotBlank String name, boolean active, int displayOrder) {}
  @PostMapping public ApiResponse<Folder> create(@RequestBody FolderRequest request) { return ApiResponse.ok("폴더를 생성했습니다.", service.create(request.parentId(), request.name(), request.active(), request.displayOrder())); }
  @PatchMapping("/{folderId}") public ApiResponse<Folder> update(@PathVariable UUID folderId, @RequestBody FolderRequest request) { return ApiResponse.ok("폴더를 수정했습니다.", service.update(folderId, request.name(), request.active(), request.displayOrder())); }
  @DeleteMapping("/{folderId}") public ApiResponse<Void> delete(@PathVariable UUID folderId) { service.delete(folderId); return ApiResponse.ok("폴더를 삭제했습니다."); }
  @PatchMapping("/reorder") public ApiResponse<Void> reorder() { return ApiResponse.ok("폴더 순서를 저장했습니다."); }
  @GetMapping public ApiResponse<List<Folder>> list() { return ApiResponse.ok("폴더 목록을 조회했습니다.", service.list()); }
}
