package br.com.pferreira.service;

import br.com.pferreira.dao.IProdutoDAO;
import br.com.pferreira.domain.Produto;
import br.com.pferreira.service.generic.GenericService;
import br.com.pferreira.service.generic.IGenericService;

/**
 * @author Pedro Ferreira
 */

public class ProdutoService extends GenericService<Produto, String> implements IProdutoService {

  public ProdutoService(IProdutoDAO dao) {
    super(dao);
  }
}
