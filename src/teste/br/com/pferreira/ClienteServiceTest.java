package br.com.pferreira;

import br.com.pferreira.dao.ClienteDAOMock;
import br.com.pferreira.dao.IClienteDAO;
import br.com.pferreira.domain.Cliente;
import br.com.pferreira.exception.TipoChaveNaoEncontradaException;
import br.com.pferreira.service.ClienteService;
import br.com.pferreira.service.IClienteService;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * @author Pedro Ferreira
 */

public class ClienteServiceTest {
  private IClienteService cs;

  private Cliente cliente;

  public ClienteServiceTest(){
    IClienteDAO dao = new ClienteDAOMock();
    cs = new ClienteService(dao);
  }

  @Before
  public void init(){
    cliente = new Cliente();
    cliente.setCidade("Java");
    cliente.setCpf(1234567891011L);
    cliente.setEnd("End");
    cliente.setNome("Paulo");
    cliente.setNumero(235);
    cliente.setTel(00000000000L);
    cliente.setEstado("SP");
  }

  @Test
  public void pesquisarCliente(){
    Cliente clienteConsultado = cs.buscarCpf(cliente.getCpf());

    Assert.assertNotNull(clienteConsultado);
  }

  @Test
  public void salvarCliente() throws TipoChaveNaoEncontradaException {
    Boolean retorno = cs.cadastrar(cliente);

    Assert.assertTrue(retorno);
  }

  @Test
  public void excluirCliente(){
    cs.excluir(cliente.getCpf());
  }

  @Test
  public void alterarCliente() throws TipoChaveNaoEncontradaException {
    cliente.setNome("Marcao");
    cs.alterar(cliente);

    Assert.assertEquals("Marcao", cliente.getNome());
  }
}
