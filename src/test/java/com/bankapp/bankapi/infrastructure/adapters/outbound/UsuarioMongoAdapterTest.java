package com.bankapp.bankapi.infrastructure.adapters.outbound;

import com.bankapp.bankapi.domain.entity.Usuario;
import com.bankapp.bankapi.domain.model.Paginacao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UsuarioMongoAdapterTest {

  private SpringDataUsuarioRepository repository;
  private UsuarioMongoAdapter adapter;

  @BeforeEach
  void setUp() {
    repository = mock(SpringDataUsuarioRepository.class);
    adapter = new UsuarioMongoAdapter(repository);
  }

  @Test
  void salvarDeveConverterDominioParaEntityEDominioDeVolta() {
    Usuario usuario = new Usuario("1", "Ana", "123", new BigDecimal("50.00"));
    when(repository.save(any(UsuarioEntity.class)))
      .thenAnswer(inv -> inv.getArgument(0));

    Usuario resultado = adapter.salvar(usuario);

    assertEquals("1", resultado.getId());
    assertEquals("Ana", resultado.getNome());
    assertEquals("123", resultado.getCpf());
    assertEquals(new BigDecimal("50.00"), resultado.getSaldo());
    verify(repository).save(argThat(e ->
      "1".equals(e.getId()) && "Ana".equals(e.getNome())
        && "123".equals(e.getCpf()) && new BigDecimal("50.00").equals(e.getSaldo())));
  }

  @Test
  void salvarDeveUsarValoresRetornadosPeloRepositorio() {
    when(repository.save(any(UsuarioEntity.class)))
      .thenReturn(new UsuarioEntity("gerado", "Ana", "123", new BigDecimal("10.00")));

    Usuario resultado = adapter.salvar(new Usuario(null, "Ana", "123", null));

    assertEquals("gerado", resultado.getId());
  }

  @Test
  void removerDeveExcluirEntityEncontrada() {
    UsuarioEntity entity = new UsuarioEntity("1", "Ana", "123", BigDecimal.TEN);
    when(repository.findById("1")).thenReturn(Optional.of(entity));

    adapter.remover("1");

    verify(repository).delete(entity);
  }

  @Test
  void removerDeveFalharQuandoUsuarioNaoExiste() {
    when(repository.findById("1")).thenReturn(Optional.empty());

    assertThrows(RuntimeException.class, () -> adapter.remover("1"));
    verify(repository, never()).delete(any());
  }

  @Test
  void listarDeveMapearPaginaDeEntitiesParaDominio() {
    List<UsuarioEntity> entities = List.of(
      new UsuarioEntity("1", "Ana", "123", new BigDecimal("10.00")),
      new UsuarioEntity("2", "Bruno", "456", new BigDecimal("20.00")));
    PageImpl<UsuarioEntity> page = new PageImpl<>(entities,
      PageRequest.of(0, 10, Sort.by("id")), 2);
    when(repository.findAll(any(PageRequest.class))).thenReturn(page);

    Paginacao<Usuario> resultado = adapter.listar(0, 10);

    assertEquals(2, resultado.conteudo().size());
    assertEquals("Ana", resultado.conteudo().get(0).getNome());
    assertEquals("Bruno", resultado.conteudo().get(1).getNome());
    assertEquals(0, resultado.pagina());
    assertEquals(10, resultado.tamanho());
    assertEquals(2, resultado.totalElementos());
    assertEquals(1, resultado.totalPaginas());
    verify(repository).findAll(PageRequest.of(0, 10, Sort.by("id")));
  }

  @Test
  void listarDeveRetornarPaginaVaziaQuandoRepositorioVazio() {
    PageImpl<UsuarioEntity> page = new PageImpl<>(List.of(),
      PageRequest.of(0, 10, Sort.by("id")), 0);
    when(repository.findAll(any(PageRequest.class))).thenReturn(page);

    Paginacao<Usuario> resultado = adapter.listar(0, 10);

    assertTrue(resultado.conteudo().isEmpty());
    assertEquals(0, resultado.totalElementos());
  }

  @Test
  void buscarPorIdDeveRetornarUsuarioQuandoEncontrado() {
    when(repository.findById("1"))
      .thenReturn(Optional.of(new UsuarioEntity("1", "Ana", "123", new BigDecimal("10.00"))));

    Optional<Usuario> resultado = adapter.buscarPorId("1");

    assertTrue(resultado.isPresent());
    assertEquals("Ana", resultado.get().getNome());
    assertEquals(new BigDecimal("10.00"), resultado.get().getSaldo());
  }

  @Test
  void buscarPorIdDeveRetornarVazioQuandoNaoEncontrado() {
    when(repository.findById("1")).thenReturn(Optional.empty());

    assertTrue(adapter.buscarPorId("1").isEmpty());
  }
}
