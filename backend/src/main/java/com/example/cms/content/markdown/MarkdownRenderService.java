package com.example.cms.content.markdown;

import org.springframework.stereotype.Service;

@Service
public class MarkdownRenderService {
  public String render(String markdown) {
    String safe = markdown == null ? "" : markdown.replaceAll("(?is)<script.*?>.*?</script>", "").replace("javascript:", "");
    return safe.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
        .replaceAll("(?m)^# (.*)$", "<h1>$1</h1>")
        .replace("\n", "<br />");
  }
}
