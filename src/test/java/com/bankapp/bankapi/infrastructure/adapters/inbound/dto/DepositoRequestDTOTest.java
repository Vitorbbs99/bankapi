package com.bankapp.bankapi.infrastructure.adapters.inbound.dto;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class DepositoRequestDTOTest {

  @Test
  void accessorsDevemRetornarValorConstrido() {
    DepositoRequestDTO dto = new DepositoRequestDTO(new BigDecimal("25.50"));

    assertEquals(new BigDecimal("25.50"), dto.valor());
  }

  @Test
  void deveAceitarValorNulo() {
    DepositoRequestDTO dto = new DepositoRequestDTO(null);

    assertNull(dto.valor());
  }
}
