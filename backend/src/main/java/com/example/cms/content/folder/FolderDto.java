package com.example.cms.content.folder;
import java.util.UUID;
public record FolderDto(UUID id, UUID parentId, String name, boolean active, int displayOrder, long version) {}
