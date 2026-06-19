package com.example.cms.portal;
import com.example.cms.common.error.*; import com.example.cms.content.document.*; import org.springframework.stereotype.Service; import java.util.UUID;
@Service public class PortalDocumentService { private final DocumentService documents; public PortalDocumentService(DocumentService documents){this.documents=documents;} public Document get(UUID id){ Document d=documents.find(id); if(d.status()!=DocumentStatus.PUBLISHED) throw new BusinessException(ErrorCode.NOT_FOUND, "열람 가능한 문서가 아닙니다."); return d; } }
