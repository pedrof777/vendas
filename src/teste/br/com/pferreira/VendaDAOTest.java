package br.com.pferreira;

import br.com.pferreira.dao.*;
import br.com.pferreira.domain.Cliente;
import br.com.pferreira.domain.Produto;
import br.com.pferreira.domain.Venda;
import br.com.pferreira.exception.TipoChaveNaoEncontradaException;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * @author Pedro Ferreira
 */

public class VendaDAOTest {

  private IVendaDAO vendaDAO;

  private IClienteDAO clienteDAO;

  private IProdutoDAO produtoDAO;

  private Cliente cliente;

  private Produto produto;

  public VendaDAOTest(){
    vendaDAO = new VendaDAO();
    clienteDAO = new ClienteDAO();
    produtoDAO = new ProdutoDAO();
  }

  @Before
  public void init() throws TipoChaveNaoEncontradaException {
    this.cliente = cadastrarCliente();
    this.produto = cadastrarProduto("B6", BigDecimal.TEN);
  }

  @Test
  public void pesquisar() throws TipoChaveNaoEncontradaException {
    Venda venda = criarVenda("B");
    Boolean retorno = vendaDAO.cadastrar(venda);
    Assert.assertTrue(retorno);

    Venda vendaConsulta = vendaDAO.consultar(venda.getCodigo());
    Assert.assertNotNull(vendaConsulta);
    Assert.assertEquals(venda.getCodigo(), vendaConsulta.getCodigo());
  }

  @Test
  public void salvar() throws TipoChaveNaoEncontradaException {
    Venda venda = criarVenda("B2");
    Boolean retorno = vendaDAO.cadastrar(venda);
    Assert.assertTrue(retorno);
    Assert.assertTrue(venda.getValorTotal().equals(BigDecimal.valueOf(20)));
    Assert.assertTrue(venda.getStatus().equals(Venda.Status.INICIADA));
  }

  @Test
  public void cancelarVenda() throws TipoChaveNaoEncontradaException {
    String codigoVenda = "B3";
    Venda venda = criarVenda(codigoVenda);
    Boolean retorno = vendaDAO.cadastrar(venda);

    Assert.assertTrue(retorno);
    Assert.assertNotNull(venda);
    Assert.assertEquals(codigoVenda, venda.getCodigo());

    venda.setStatus(Venda.Status.CANCELADA);
    vendaDAO.alterar(venda);

    Venda vendaConsultada = vendaDAO.consultar(codigoVenda);
    Assert.assertEquals(codigoVenda, vendaConsultada.getCodigo());
    Assert.assertEquals(Venda.Status.CANCELADA, vendaConsultada.getStatus());
  }

  @Test
  public void adicionarMaisProdutoDoMesmo() throws TipoChaveNaoEncontradaException{
    String codigoVenda = "B4";
    Venda venda = criarVenda(codigoVenda);
    Boolean retorno = vendaDAO.cadastrar(venda);

    Assert.assertTrue(retorno);
    Assert.assertNotNull(venda);
    Assert.assertEquals(codigoVenda, venda.getCodigo());

    Venda vendaConsultada = vendaDAO.consultar(codigoVenda);
    vendaConsultada.adicionarProduto(produto, 1 );

    Assert.assertTrue(venda.getQuantidadeTotalProdutos() == 3);
    Assert.assertTrue(venda.getValorTotal().equals(BigDecimal.valueOf(30)));
    Assert.assertTrue(venda.getStatus().equals(Venda.Status.INICIADA));
  }

  @Test
  public void adicionarMaisProdutoDiferente() throws TipoChaveNaoEncontradaException {
    String codigoVenda = "B5";
    Venda venda = criarVenda(codigoVenda);
    Boolean retorno = vendaDAO.cadastrar(venda);

    Assert.assertTrue(retorno);
    Assert.assertNotNull(venda);
    Assert.assertEquals(codigoVenda, venda.getCodigo());

    Produto prod = cadastrarProduto(codigoVenda, BigDecimal.valueOf(60));
    Assert.assertNotNull(prod);
    Assert.assertEquals(codigoVenda, prod.getCodigo());

    Venda vendaConsultada = vendaDAO.consultar(codigoVenda);
    vendaConsultada.adicionarProduto(produto, 1 );

    Assert.assertTrue(venda.getQuantidadeTotalProdutos() == 3);
    Assert.assertTrue(venda.getValorTotal().equals(BigDecimal.valueOf(30)));
    Assert.assertTrue(venda.getStatus().equals(Venda.Status.INICIADA));
  }

  @Test
  public void salvaProdutoExistente() throws TipoChaveNaoEncontradaException {
    Venda venda = criarVenda("B6");
    Boolean retorno = vendaDAO.cadastrar(venda);
    Assert.assertTrue(retorno);

    Boolean retorno1 = vendaDAO.cadastrar(venda);
    Assert.assertFalse(retorno1);
    Assert.assertTrue(venda.getStatus().equals(Venda.Status.INICIADA));
  }

  @Test
  public void removerProduto() throws TipoChaveNaoEncontradaException {
    String criarCodigoVenda = "B7";
    Venda venda = criarVenda(criarCodigoVenda);
    Boolean retorno = vendaDAO.cadastrar(venda);
    Assert.assertTrue(retorno);
    Assert.assertNotNull(venda);
    Assert.assertEquals(criarCodigoVenda, venda.getCodigo());

    Produto prod = cadastrarProduto(criarCodigoVenda, BigDecimal.valueOf(60));
    Assert.assertNotNull(prod);
    Assert.assertEquals(criarCodigoVenda, prod.getCodigo());

    Venda vendaConsultada = vendaDAO.consultar(criarCodigoVenda);
    vendaConsultada.adicionarProduto(prod, 1);
    Assert.assertTrue(venda.getQuantidadeTotalProdutos() == 3);
    Assert.assertTrue(venda.getValorTotal().equals(BigDecimal.valueOf(80)));


    vendaConsultada.removerProduto(prod, 1);
    Assert.assertTrue(venda.getQuantidadeTotalProdutos() == 2);
    Assert.assertTrue(venda.getValorTotal().equals(BigDecimal.valueOf(20)));
    Assert.assertTrue(venda.getStatus().equals(Venda.Status.INICIADA));
  }

  @Test
  public void removerApenasUmProduto() throws TipoChaveNaoEncontradaException {
    String criarCodigoVenda = "B8";
    Venda venda = criarVenda(criarCodigoVenda);
    Boolean retorno = vendaDAO.cadastrar(venda);
    Assert.assertTrue(retorno);
    Assert.assertNotNull(venda);
    Assert.assertEquals(criarCodigoVenda, venda.getCodigo());

    Produto prod = cadastrarProduto(criarCodigoVenda, BigDecimal.valueOf(60));
    Assert.assertNotNull(prod);
    Assert.assertEquals(criarCodigoVenda, prod.getCodigo());

    Venda vendaConsultada = vendaDAO.consultar(criarCodigoVenda);
    vendaConsultada.adicionarProduto(prod, 1);
    Assert.assertTrue(venda.getQuantidadeTotalProdutos() == 3);
    Assert.assertTrue(venda.getValorTotal().equals(BigDecimal.valueOf(80)));


    vendaConsultada.removerProduto(prod, 1);
    Assert.assertTrue(venda.getQuantidadeTotalProdutos() == 2);
    Assert.assertTrue(venda.getValorTotal().equals(BigDecimal.valueOf(20)));
    Assert.assertTrue(venda.getStatus().equals(Venda.Status.INICIADA));
  }

  @Test
  public void removerTodosProdutos() throws TipoChaveNaoEncontradaException {
    String criarCodigoVenda = "B9";
    Venda venda = criarVenda(criarCodigoVenda);
    Boolean retorno = vendaDAO.cadastrar(venda);
    Assert.assertTrue(retorno);
    Assert.assertNotNull(venda);
    Assert.assertEquals(criarCodigoVenda, venda.getCodigo());

    Produto prod = cadastrarProduto(criarCodigoVenda, BigDecimal.valueOf(60));
    Assert.assertNotNull(prod);
    Assert.assertEquals(criarCodigoVenda, prod.getCodigo());

    Venda vendaConsultada = vendaDAO.consultar(criarCodigoVenda);
    vendaConsultada.adicionarProduto(prod, 1);
    Assert.assertTrue(venda.getQuantidadeTotalProdutos() == 3);
    Assert.assertTrue(venda.getValorTotal().equals(BigDecimal.valueOf(80)));


    vendaConsultada.removerTodosProdutos();
    Assert.assertTrue(venda.getQuantidadeTotalProdutos() == 0);
    Assert.assertTrue(venda.getValorTotal().equals(BigDecimal.valueOf(0)));
    Assert.assertTrue(venda.getStatus().equals(Venda.Status.INICIADA));
  }

  @Test
  public void finalizarProduto() throws TipoChaveNaoEncontradaException {
    String criarCodigoVenda = "B10";
    Venda venda = criarVenda(criarCodigoVenda);
    Boolean retorno = vendaDAO.cadastrar(venda);
    Assert.assertTrue(retorno);
    Assert.assertNotNull(venda);
    Assert.assertEquals(criarCodigoVenda, venda.getCodigo());

    vendaDAO.finalizarVenda(venda);

    Venda vendaConsultada = vendaDAO.consultar(criarCodigoVenda);
    Assert.assertEquals(venda.getCodigo(), vendaConsultada.getCodigo());
    Assert.assertEquals(venda.getStatus(), vendaConsultada.getStatus());
  }

  @Test(expected = UnsupportedOperationException.class)
  public void tentarAdicionarProdutosVendaFinalizada() throws TipoChaveNaoEncontradaException {
    String criarCodigoVenda = "B11";
    Venda venda = criarVenda(criarCodigoVenda);
    Boolean retorno = vendaDAO.cadastrar(venda);
    Assert.assertTrue(retorno);
    Assert.assertNotNull(venda);
    Assert.assertEquals(criarCodigoVenda, venda.getCodigo());

    vendaDAO.finalizarVenda(venda);
    Venda vendaConsultada = vendaDAO.consultar(criarCodigoVenda);
    Assert.assertEquals(venda.getCodigo(), vendaConsultada.getCodigo());
    Assert.assertEquals(venda.getStatus(), vendaConsultada.getStatus());

    vendaConsultada.adicionarProduto(this.produto, 1);
  }

  private Produto cadastrarProduto(String codigo, BigDecimal valor) throws TipoChaveNaoEncontradaException {
    Produto produto = new Produto();
    produto.setCodigo(codigo);
    produto.setNome("Alicate");
    produto.setDescricao("Alicate leve ");
    produto.setValor(valor);
    produtoDAO.cadastrar(produto);
    return produto;
  }

  private Cliente cadastrarCliente() throws TipoChaveNaoEncontradaException {
    cliente = new Cliente();
    cliente.setCidade("Java");
    cliente.setCpf(1234567891011L);
    cliente.setEnd("End");
    cliente.setNome("Paulo");
    cliente.setNumero(235);
    cliente.setTel(00000000000L);
    cliente.setEstado("SP");
    clienteDAO.cadastrar(cliente);
    return cliente;
  }

  private Venda criarVenda(String codigo){
    Venda venda = new Venda();
    venda.setCodigo(codigo);
    venda.setDataVenda(Instant.now());
    venda.setCliente(this.cliente);
    venda.setStatus(Venda.Status.INICIADA);
    venda.adicionarProduto(this.produto, 2);
    return venda;

  }
}
