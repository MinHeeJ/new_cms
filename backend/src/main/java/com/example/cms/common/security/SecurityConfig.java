package com.example.cms.common.security;

import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityConfig {
  public Role currentRole() { return Role.ADMIN; }
}
