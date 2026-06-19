package com.example.cms.content.document;

import org.springframework.stereotype.Repository;
import java.time.Instant;
import java.util.*;

@Repository
public class DocumentRepository {
  private final Map<UUID, Document> store = new LinkedHashMap<>();
  public Document save(Document document) { store.put(document.id(), document); return document; }
  public Optional<Document> findById(UUID id) { return Optional.ofNullable(store.get(id)); }
  public List<Document> findAll() { return store.values().stream().filter(d -> d.status() != DocumentStatus.DELETED).toList(); }
  public List<Document> published() { return store.values().stream().filter(d -> d.status() == DocumentStatus.PUBLISHED).toList(); }
  public Document create(UUID folderId, String title, String body, int order) { return save(new Document(UUID.randomUUID(), folderId, title, body, null, null, DocumentStatus.DRAFT, order, null, Instant.now(), 1)); }
}
