package com.example.cms.attachment;
import org.springframework.stereotype.Repository; import java.util.*;
@Repository public class AttachmentRepository { private final Map<UUID,Attachment> store=new LinkedHashMap<>(); public Attachment save(Attachment a){store.put(a.id(),a);return a;} public Optional<Attachment> findById(UUID id){return Optional.ofNullable(store.get(id));} public List<Attachment> byDocument(UUID documentId){return store.values().stream().filter(a->a.documentId().equals(documentId) && !"DELETED".equals(a.status())).toList();} }
