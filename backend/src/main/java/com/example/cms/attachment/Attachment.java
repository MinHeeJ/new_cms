package com.example.cms.attachment;
import java.util.*; public record Attachment(UUID id, UUID documentId, String originalFilename, String storageKey, String contentType, String extension, long fileSize, String status) {}
