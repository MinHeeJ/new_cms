package com.example.cms.content.document;
import java.util.UUID;
public record DocumentDto(UUID id, UUID folderId, String title, String markdownBody, DocumentStatus status, int displayOrder, long version) {}
