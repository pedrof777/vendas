package br.com.pferreira;

import br.com.pferreira.dao.IProdutoDAO;
import br.com.pferreira.dao.ProdutoDAOMock;
import br.com.pferreira.domain.Produto;
import br.com.pferreira.exception.TipoChaveNaoEncontradaException;
import br.com.pferreira.service.IProdutoService;
import br.com.pferreira.service.ProdutoService;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;

/**
 * @author Pedro Ferreira
 */

public class ProdutoServiceTest {

  private IProdutoService produtoService;

  private Produto produto;

  public ProdutoServiceTest(){
    IProdutoDAO dao = new ProdutoDAOMock();
    produtoService = new ProdutoService(dao);
  }

  @Before
  public void init(){
    produto = new Produto();
    produto.setCodigo("B5");
    produto.setNome("Alicate");
    produto.setDescricao("Alicate leve ");
    produto.setValor(BigDecimal.TEN);
  }

  @Test
  public void pesquisar(){
    Produto produtoPesquisado = this.produtoService.consultar(produto.getCodigo());

    Assert.assertNotNull(produtoPesquisado);
  }

  @Test
  public void salvar() throws TipoChaveNaoEncontradaException {
    Boolean retorno = produtoService.cadastrar(produto);

    Assert.assertTrue(retorno);
  }

  @Test
  public void excluir(){
    produtoService.excluir(produto.getCodigo());
  }

  @Test
  public void alterarProduto() throws TipoChaveNaoEncontradaException {
    produto.setNome("Tesoura");
    produtoService.alterar(produto);

    Assert.assertEquals("Tesoura", produto.getNome());
  }
}
