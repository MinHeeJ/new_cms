package com.example.cms.content.folder;

import java.time.Instant;
import java.util.UUID;

public record Folder(UUID id, UUID parentId, String name, boolean active, int displayOrder, Instant createdAt, Instant updatedAt, long version) {}
