package br.com.pferreira.service.generic;

import br.com.pferreira.dao.IPersistente;
import br.com.pferreira.dao.generic.IGenericDAO;
import br.com.pferreira.exception.TipoChaveNaoEncontradaException;

import java.io.Serializable;
import java.util.Collection;

/**
 * @author Pedro Ferreira
 */

public abstract class GenericService<T extends IPersistente, E extends Serializable> implements IGenericService<T,E> {
  protected IGenericDAO<T,E> dao;

  public GenericService(IGenericDAO<T, E> dao) {
    this.dao = dao;
  }

  @Override
  public Boolean cadastrar(T entity) throws TipoChaveNaoEncontradaException {
    return this.dao.cadastrar(entity);
  }

  @Override
  public void excluir(E valor) {
    this.dao.excluir(valor);
  }

  @Override
  public void alterar(T entity) throws TipoChaveNaoEncontradaException {
    this.dao.alterar(entity);
  }

  @Override
  public T consultar(E valor) {
    return this.dao.consultar(valor);
  }

  @Override
  public Collection<T> buscarTodos() {
    return this.dao.buscarTodos();
  }

}
