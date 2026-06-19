package com.example.cms.content.document;

import java.time.Instant;
import java.util.UUID;

public record Document(UUID id, UUID folderId, String title, String markdownBody, String publishedTitle, String publishedBody, DocumentStatus status, int displayOrder, Instant publishedAt, Instant updatedAt, long version) {}
