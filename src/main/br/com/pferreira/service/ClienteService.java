package br.com.pferreira.service;

import br.com.pferreira.dao.IClienteDAO;
import br.com.pferreira.domain.Cliente;
import br.com.pferreira.exception.TipoChaveNaoEncontradaException;
import br.com.pferreira.service.generic.GenericService;
import br.com.pferreira.service.generic.IGenericService;

import java.util.Collection;
import java.util.List;

/**
 * @author Pedro Ferreira
 */

public class ClienteService extends GenericService<Cliente, Long> implements IClienteService{

  public ClienteService(IClienteDAO clienteDAO) {
    super(clienteDAO);
  }


  @Override
  public Cliente buscarCpf(Long cpf) {
    return this.dao.consultar(cpf);
  }
}
