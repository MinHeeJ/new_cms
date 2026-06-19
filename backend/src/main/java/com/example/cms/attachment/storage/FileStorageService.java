package com.example.cms.attachment.storage;
public interface FileStorageService { String save(String filename, byte[] bytes); boolean exists(String storageKey); }
