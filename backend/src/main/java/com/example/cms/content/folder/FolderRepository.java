package com.example.cms.content.folder;

import org.springframework.stereotype.Repository;
import java.time.Instant;
import java.util.*;

@Repository
public class FolderRepository {
  private final Map<UUID, Folder> store = new LinkedHashMap<>();
  public Folder save(Folder folder) { store.put(folder.id(), folder); return folder; }
  public Optional<Folder> findById(UUID id) { return Optional.ofNullable(store.get(id)); }
  public List<Folder> findAll() { return store.values().stream().sorted(java.util.Comparator.comparingInt(Folder::displayOrder)).toList(); }
  public void delete(UUID id) { store.remove(id); }
  public Folder create(UUID parentId, String name, boolean active, int order) { return save(new Folder(UUID.randomUUID(), parentId, name, active, order, Instant.now(), Instant.now(), 1)); }
}
