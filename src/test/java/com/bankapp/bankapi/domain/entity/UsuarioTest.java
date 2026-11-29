package com.bankapp.bankapi.domain.entity;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

  @Test
  void construtorSemArgumentosDeveCriarInstanciaVazia() {
    Usuario usuario = new Usuario();

    assertNull(usuario.getId());
    assertNull(usuario.getNome());
    assertNull(usuario.getCpf());
    assertNull(usuario.getSaldo());
  }

  @Test
  void construtorCompletoDeveInicializarTodosOsCampos() {
    Usuario usuario = new Usuario("1", "Ana", "123", new BigDecimal("10.00"));

    assertEquals("1", usuario.getId());
    assertEquals("Ana", usuario.getNome());
    assertEquals("123", usuario.getCpf());
    assertEquals(new BigDecimal("10.00"), usuario.getSaldo());
  }

  @Test
  void settersDevemAtualizarCampos() {
    Usuario usuario = new Usuario();

    usuario.setId("1");
    usuario.setNome("Ana");
    usuario.setCpf("123");
    usuario.setSaldo(new BigDecimal("99.00"));

    assertEquals("1", usuario.getId());
    assertEquals("Ana", usuario.getNome());
    assertEquals("123", usuario.getCpf());
    assertEquals(new BigDecimal("99.00"), usuario.getSaldo());
  }
}
