package br.com.pferreira.service.generic;

import br.com.pferreira.dao.IPersistente;
import br.com.pferreira.exception.TipoChaveNaoEncontradaException;

import java.io.Serializable;
import java.util.Collection;

/**
 * @author Pedro Ferreira
 */

public interface IGenericService<T extends IPersistente, E extends Serializable> {

  public Boolean cadastrar(T entity) throws TipoChaveNaoEncontradaException;

  public void excluir(E valor) ;

  public void alterar(T entity) throws TipoChaveNaoEncontradaException;

  public T consultar(E valor);

  public Collection<T> buscarTodos();
}
