package com.example.cms.attachment.storage;
import org.springframework.stereotype.Service; import java.util.UUID;
@Service public class LocalFileStorageService implements FileStorageService { public String save(String filename, byte[] bytes){ return UUID.randomUUID()+"-"+filename.replaceAll("[^A-Za-z0-9._-]", "_"); } public boolean exists(String storageKey){ return storageKey != null && !storageKey.isBlank(); } }
