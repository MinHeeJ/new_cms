package com.example.cms.data.audit;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class AuditLogQueryService { public List<AuditLog> list(){return List.of(new AuditLog("audit-1","SUCCESS","콘텐츠 변경 이력"));} }
