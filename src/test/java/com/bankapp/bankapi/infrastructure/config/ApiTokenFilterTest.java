package com.bankapp.bankapi.infrastructure.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ApiTokenFilterTest {

  private static final String TOKEN = "segredo";

  @AfterEach
  void tearDown() {
    SecurityContextHolder.clearContext();
  }

  @Test
  void deveAutenticarQuandoTokenValido() throws Exception {
    ApiTokenFilter filter = new ApiTokenFilter(TOKEN);
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addHeader("Authorization", "Bearer " + TOKEN);
    MockHttpServletResponse response = new MockHttpServletResponse();
    FilterChain chain = mock(FilterChain.class);

    filter.doFilter(request, response, chain);

    assertNotNull(SecurityContextHolder.getContext().getAuthentication());
    assertEquals("api-token",
      SecurityContextHolder.getContext().getAuthentication().getName());
    verify(chain).doFilter(request, response);
  }

  @Test
  void naoDeveAutenticarQuandoTokenInvalido() throws Exception {
    ApiTokenFilter filter = new ApiTokenFilter(TOKEN);
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addHeader("Authorization", "Bearer errado");
    MockHttpServletResponse response = new MockHttpServletResponse();
    FilterChain chain = mock(FilterChain.class);

    filter.doFilter(request, response, chain);

    assertNull(SecurityContextHolder.getContext().getAuthentication());
    verify(chain).doFilter(request, response);
  }

  @Test
  void naoDeveAutenticarQuandoHeaderAusente() throws Exception {
    ApiTokenFilter filter = new ApiTokenFilter(TOKEN);
    MockHttpServletRequest request = new MockHttpServletRequest();
    MockHttpServletResponse response = new MockHttpServletResponse();
    FilterChain chain = mock(FilterChain.class);

    filter.doFilter(request, response, chain);

    assertNull(SecurityContextHolder.getContext().getAuthentication());
    verify(chain).doFilter(request, response);
  }

  @Test
  void naoDeveAutenticarQuandoHeaderNaoEhBearer() throws Exception {
    ApiTokenFilter filter = new ApiTokenFilter(TOKEN);
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addHeader("Authorization", "Basic " + TOKEN);
    MockHttpServletResponse response = new MockHttpServletResponse();
    FilterChain chain = mock(FilterChain.class);

    filter.doFilter(request, response, chain);

    assertNull(SecurityContextHolder.getContext().getAuthentication());
    verify(chain).doFilter(request, response);
  }

  @Test
  void devePropagarExcecaoDaChain() throws Exception {
    ApiTokenFilter filter = new ApiTokenFilter(TOKEN);
    HttpServletRequest request = mock(HttpServletRequest.class);
    when(request.getHeader("Authorization")).thenReturn("Bearer " + TOKEN);
    HttpServletResponse response = mock(HttpServletResponse.class);
    FilterChain chain = mock(FilterChain.class);
    doThrow(new jakarta.servlet.ServletException("falha"))
      .when(chain).doFilter(request, response);

    assertThrows(jakarta.servlet.ServletException.class,
      () -> filter.doFilter(request, response, chain));
  }

  @Test
  void deveAutenticarComTokenUtf8() throws Exception {
    ApiTokenFilter filter = new ApiTokenFilter("token-ção");
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addHeader("Authorization", "Bearer token-ção");
    MockHttpServletResponse response = new MockHttpServletResponse();
    FilterChain chain = mock(FilterChain.class);

    filter.doFilter(request, response, chain);

    assertNotNull(SecurityContextHolder.getContext().getAuthentication());
    verify(chain).doFilter(request, response);
  }
}
