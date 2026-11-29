package com.bankapp.bankapi.infrastructure.adapters.inbound.dto;

import com.bankapp.bankapi.domain.entity.Usuario;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioResponseDTOTest {

  @Test
  void doDominioDeveMapearTodosOsCampos() {
    Usuario usuario = new Usuario("1", "Ana", "123", new BigDecimal("50.00"));

    UsuarioResponseDTO dto = UsuarioResponseDTO.doDominio(usuario);

    assertEquals("1", dto.id());
    assertEquals("Ana", dto.nome());
    assertEquals("123", dto.cpf());
    assertEquals(new BigDecimal("50.00"), dto.saldo());
  }

  @Test
  void accessorsDevemRetornarValoresConstruidos() {
    UsuarioResponseDTO dto = new UsuarioResponseDTO("1", "Ana", "123", new BigDecimal("10.00"));

    assertEquals("1", dto.id());
    assertEquals("Ana", dto.nome());
    assertEquals("123", dto.cpf());
    assertEquals(new BigDecimal("10.00"), dto.saldo());
  }
}
