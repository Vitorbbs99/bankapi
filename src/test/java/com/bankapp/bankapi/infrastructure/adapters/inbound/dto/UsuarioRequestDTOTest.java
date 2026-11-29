package com.bankapp.bankapi.infrastructure.adapters.inbound.dto;

import com.bankapp.bankapi.domain.entity.Usuario;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioRequestDTOTest {

  @Test
  void paraDominioDeveMapearNomeECpfIgnorandoSaldoEId() {
    UsuarioRequestDTO dto = new UsuarioRequestDTO("Ana", "123.456", new BigDecimal("99.00"));

    Usuario usuario = dto.paraDominio();

    assertNull(usuario.getId());
    assertEquals("Ana", usuario.getNome());
    assertEquals("123.456", usuario.getCpf());
    assertNull(usuario.getSaldo());
  }

  @Test
  void accessorsDevemRetornarValoresConstruidos() {
    UsuarioRequestDTO dto = new UsuarioRequestDTO("Ana", "123", new BigDecimal("10.00"));

    assertEquals("Ana", dto.nome());
    assertEquals("123", dto.cpf());
    assertEquals(new BigDecimal("10.00"), dto.saldo());
  }
}
