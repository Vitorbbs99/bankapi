package com.bankapp.bankapi.infrastructure.adapters.outbound;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioEntityTest {

  @Test
  void construtorSemArgumentosDeveCriarInstanciaVazia() {
    UsuarioEntity entity = new UsuarioEntity();

    assertNull(entity.getId());
    assertNull(entity.getNome());
    assertNull(entity.getCpf());
    assertNull(entity.getSaldo());
  }

  @Test
  void construtorCompletoDeveInicializarTodosOsCampos() {
    UsuarioEntity entity = new UsuarioEntity("1", "Ana", "123", new BigDecimal("10.00"));

    assertEquals("1", entity.getId());
    assertEquals("Ana", entity.getNome());
    assertEquals("123", entity.getCpf());
    assertEquals(new BigDecimal("10.00"), entity.getSaldo());
  }

  @Test
  void settersDevemAtualizarCampos() {
    UsuarioEntity entity = new UsuarioEntity();

    entity.setId("1");
    entity.setNome("Ana");
    entity.setCpf("123");
    entity.setSaldo(new BigDecimal("99.00"));

    assertEquals("1", entity.getId());
    assertEquals("Ana", entity.getNome());
    assertEquals("123", entity.getCpf());
    assertEquals(new BigDecimal("99.00"), entity.getSaldo());
  }
}
