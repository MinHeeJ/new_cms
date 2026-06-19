package com.example.cms.portal;
import com.example.cms.content.document.*;
import org.springframework.stereotype.Component;
@Component public class ContentVisibilityPolicy { public boolean visible(Document d) { return d.status() == DocumentStatus.PUBLISHED; } }
