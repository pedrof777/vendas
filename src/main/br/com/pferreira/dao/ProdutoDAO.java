package br.com.pferreira.dao;

import br.com.pferreira.dao.generic.GenericDAO;
import br.com.pferreira.domain.Produto;

/**
 * @author Pedro Ferreira
 */

public class ProdutoDAO extends GenericDAO<Produto, String> implements IProdutoDAO {
  public ProdutoDAO() {
    super();
  }

  @Override
  public Class<Produto> getTipoClasse() {
    return Produto.class;
  }

  @Override
  public void atualizarDados(Produto entity, Produto entityCadastrado) {
    entityCadastrado.setCodigo(entity.getCodigo());
    entityCadastrado.setDescricao(entity.getDescricao());
    entityCadastrado.setNome(entity.getNome());
    entityCadastrado.setValor(entity.getValor());
  }
}
