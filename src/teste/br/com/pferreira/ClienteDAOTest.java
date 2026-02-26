package br.com.pferreira;

import br.com.pferreira.dao.ClienteDAO;
import br.com.pferreira.dao.IClienteDAO;
import br.com.pferreira.domain.Cliente;
import br.com.pferreira.exception.TipoChaveNaoEncontradaException;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.Collection;

/**
 * @author Pedro Ferreira
 */

public class ClienteDAOTest {
  private IClienteDAO clienteDAO;
  private Cliente cliente;

  public ClienteDAOTest (){
    clienteDAO = new ClienteDAO();
  }

  @Before
  public void init() throws TipoChaveNaoEncontradaException {
    cliente = new Cliente();
    cliente.setCidade("Java");
    cliente.setCpf(1234567891011L);
    cliente.setEnd("End");
    cliente.setNome("Paulo");
    cliente.setNumero(235);
    cliente.setTel(00000000000L);
    cliente.setEstado("SP");
    clienteDAO.cadastrar(cliente);
  }

  @Test
  public void pesquisarCliente(){
    Cliente clienteConsultado = clienteDAO.consultar(cliente.getCpf());
    Assert.assertNotNull(clienteConsultado);
  }

  @Test
  public void salvarClienteTest() throws TipoChaveNaoEncontradaException {
    cliente.setCpf(45454545454L);
    Boolean retorno = clienteDAO.cadastrar(cliente);
    Assert.assertTrue(retorno);
  }

  @Test
  public void excluirTest(){
    clienteDAO. excluir(cliente.getCpf());
  }

  @Test
  public void alterarCliente() throws TipoChaveNaoEncontradaException{
    cliente.setNome("Pedrao");
    clienteDAO.alterar(cliente);
    Assert.assertEquals("Pedrao", cliente.getNome());
  }

  @Test
  public void buscarTodos(){
    Collection<Cliente> list = clienteDAO.buscarTodos();
    Assert.assertTrue(list != null);
    Assert.assertTrue(list.size() == 2);

  }

}
