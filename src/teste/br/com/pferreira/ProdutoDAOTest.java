package br.com.pferreira;

import br.com.pferreira.dao.IProdutoDAO;
import br.com.pferreira.dao.ProdutoDAO;
import br.com.pferreira.domain.Produto;
import br.com.pferreira.exception.TipoChaveNaoEncontradaException;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.Collection;

/**
 * @author Pedro Ferreira
 */

public class ProdutoDAOTest {

  private IProdutoDAO produtoDAO;

  private Produto produto;

  public ProdutoDAOTest(){
    produtoDAO = new ProdutoDAO();
  }

  @Before
  public void init() throws TipoChaveNaoEncontradaException {
    produto = new Produto();
    produto.setCodigo("B5");
    produto.setNome("Alicate");
    produto.setDescricao("Alicate leve ");
    produto.setValor(BigDecimal.TEN);
    produtoDAO.cadastrar(produto);
  }

  @Test
  public void pesquisar(){
    Produto produtoPesquisado = this.produtoDAO.consultar(this.produto.getCodigo());

    Assert.assertNotNull(produtoPesquisado);
  }

  @Test
  public void salvar() throws TipoChaveNaoEncontradaException {
    produto.setCodigo("B6");
    Boolean retorno = produtoDAO.cadastrar(produto);

    Assert.assertTrue(retorno);
  }

  @Test
  public void excluir(){
    produtoDAO.excluir(produto.getCodigo());
  }

  @Test
  public void alterarProduto() throws TipoChaveNaoEncontradaException {
    produto.setNome("Tesoura");
    produtoDAO.alterar(produto);

    Assert.assertEquals("Tesoura", produto.getNome());
  }

  @Test
  public void buscarTodos(){
    Collection<Produto> list = produtoDAO.buscarTodos();

    Assert.assertTrue(list != null);
    Assert.assertTrue(list.size() == 2);
  }
}
