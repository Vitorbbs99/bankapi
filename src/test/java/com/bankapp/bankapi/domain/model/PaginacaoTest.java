package com.bankapp.bankapi.domain.model;

import com.bankapp.bankapi.domain.entity.Usuario;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PaginacaoTest {

  @Test
  void accessorsDevemRetornarValoresConstruidos() {
    List<Usuario> conteudo = List.of(new Usuario("1", "Ana", "123", new BigDecimal("10.00")));
    Paginacao<Usuario> paginacao = new Paginacao<>(conteudo, 0, 10, 1, 1);

    assertEquals(conteudo, paginacao.conteudo());
    assertEquals(0, paginacao.pagina());
    assertEquals(10, paginacao.tamanho());
    assertEquals(1, paginacao.totalElementos());
    assertEquals(1, paginacao.totalPaginas());
  }

  @Test
  void construtorDeveDefensivamenteCopiarConteudo() {
    List<Usuario> original = new ArrayList<>();
    original.add(new Usuario("1", "Ana", "123", BigDecimal.TEN));

    Paginacao<Usuario> paginacao = new Paginacao<>(original, 0, 10, 1, 1);
    original.clear();

    assertEquals(1, paginacao.conteudo().size());
    assertThrows(UnsupportedOperationException.class,
      () -> paginacao.conteudo().add(new Usuario()));
  }
}
