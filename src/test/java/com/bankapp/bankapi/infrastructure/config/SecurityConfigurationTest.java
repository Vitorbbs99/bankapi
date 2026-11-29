package com.bankapp.bankapi.infrastructure.config;

import org.junit.jupiter.api.Test;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SecurityConfigurationTest {

  private final SecurityConfiguration configuration = new SecurityConfiguration();

  @Test
  void deveFalharQuandoTokenEstaEmBranco() {
    HttpSecurity http = mock(HttpSecurity.class);

    assertThrows(IllegalStateException.class,
      () -> configuration.securityFilterChain(http, "   "));

    verifyNoInteractions(http);
  }
}
