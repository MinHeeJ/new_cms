package com.example.cms.content.document;

import com.example.cms.common.error.*;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.*;

@Service
public class DocumentService {
  private final DocumentRepository repository;
  public DocumentService(DocumentRepository repository) { this.repository = repository; }
  public Document create(UUID folderId, String title, String body, int order) {
    if (title == null || title.isBlank()) throw new BusinessException(ErrorCode.VALIDATION_ERROR, "문서 제목을 입력해 주세요.");
    return repository.create(folderId, title.trim(), body == null ? "" : body, order);
  }
  public Document update(UUID id, UUID folderId, String title, String body, Integer order) {
    Document old = find(id);
    DocumentStatus next = old.status() == DocumentStatus.PUBLISHED ? DocumentStatus.REVIEWED : old.status();
    return repository.save(new Document(old.id(), folderId == null ? old.folderId() : folderId, title == null ? old.title() : title, body == null ? old.markdownBody() : body, old.publishedTitle(), old.publishedBody(), next, order == null ? old.displayOrder() : order, old.publishedAt(), Instant.now(), old.version()+1));
  }
  public Document review(UUID id) { Document d = find(id); return repository.save(new Document(d.id(), d.folderId(), d.title(), d.markdownBody(), d.publishedTitle(), d.publishedBody(), DocumentStatus.REVIEWED, d.displayOrder(), d.publishedAt(), Instant.now(), d.version()+1)); }
  public Document publish(UUID id) { Document d = find(id); if (d.status() != DocumentStatus.REVIEWED) throw new BusinessException(ErrorCode.CONFLICT, "검토 완료 문서만 발행할 수 있습니다."); return repository.save(new Document(d.id(), d.folderId(), d.title(), d.markdownBody(), d.title(), d.markdownBody(), DocumentStatus.PUBLISHED, d.displayOrder(), Instant.now(), Instant.now(), d.version()+1)); }
  public Document unpublish(UUID id) { Document d = find(id); return repository.save(new Document(d.id(), d.folderId(), d.title(), d.markdownBody(), d.publishedTitle(), d.publishedBody(), DocumentStatus.UNPUBLISHED, d.displayOrder(), d.publishedAt(), Instant.now(), d.version()+1)); }
  public void delete(UUID id) { Document d = find(id); repository.save(new Document(d.id(), d.folderId(), d.title(), d.markdownBody(), d.publishedTitle(), d.publishedBody(), DocumentStatus.DELETED, d.displayOrder(), d.publishedAt(), Instant.now(), d.version()+1)); }
  public Document find(UUID id) { return repository.findById(id).orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND)); }
  public List<Document> list() { return repository.findAll(); }
  public List<Document> published() { return repository.published(); }
}
