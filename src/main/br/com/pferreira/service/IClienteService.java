package br.com.pferreira.service;

import br.com.pferreira.domain.Cliente;
import br.com.pferreira.exception.TipoChaveNaoEncontradaException;

/**
 * @author Pedro Ferreira
 */

public interface IClienteService {

  Boolean cadastrar(Cliente cliente) throws TipoChaveNaoEncontradaException;

  Cliente buscarCpf(Long cpf);

  void excluir(Long cpf);

  void alterar(Cliente cliente) throws TipoChaveNaoEncontradaException;
}
