package com.example.cms.content.folder;

import com.example.cms.common.error.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class FolderService {
  private final FolderRepository repository;
  public FolderService(FolderRepository repository) { this.repository = repository; }
  public Folder create(UUID parentId, String name, boolean active, int order) {
    if (name == null || name.isBlank()) throw new BusinessException(ErrorCode.VALIDATION_ERROR, "폴더명을 입력해 주세요.");
    return repository.create(parentId, name.trim(), active, order);
  }
  public Folder update(UUID id, String name, Boolean active, Integer order) {
    Folder old = repository.findById(id).orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND));
    Folder updated = new Folder(old.id(), old.parentId(), name == null ? old.name() : name, active == null ? old.active() : active, order == null ? old.displayOrder() : order, old.createdAt(), java.time.Instant.now(), old.version()+1);
    return repository.save(updated);
  }
  public void delete(UUID id) { repository.delete(id); }
  public List<Folder> list() { return repository.findAll(); }
}
