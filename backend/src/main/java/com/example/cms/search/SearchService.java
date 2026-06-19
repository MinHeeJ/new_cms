package com.example.cms.search;
import com.example.cms.content.document.*; import org.springframework.stereotype.Service; import java.util.*;
@Service public class SearchService { private final DocumentService documents; public SearchService(DocumentService documents){this.documents=documents;} public List<Document> search(String q){ if(q==null || q.isBlank()) return List.of(); String needle=q.toLowerCase(); return documents.published().stream().filter(d -> d.title().toLowerCase().contains(needle) || (d.publishedBody()!=null && d.publishedBody().toLowerCase().contains(needle))).toList(); } }
