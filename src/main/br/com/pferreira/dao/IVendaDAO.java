package br.com.pferreira.dao;

import br.com.pferreira.dao.generic.IGenericDAO;
import br.com.pferreira.domain.Venda;
import br.com.pferreira.exception.TipoChaveNaoEncontradaException;

/**
 * @author Pedro Ferreira
 */

public interface IVendaDAO extends IGenericDAO<Venda, String> {
  public void finalizarVenda(Venda vd) throws TipoChaveNaoEncontradaException;
}
