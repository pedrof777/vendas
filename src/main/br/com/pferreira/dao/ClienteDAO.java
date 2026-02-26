package br.com.pferreira.dao;

import br.com.pferreira.dao.generic.GenericDAO;
import br.com.pferreira.dao.generic.SingletonMap;
import br.com.pferreira.domain.Cliente;

/**
 * @author Pedro Ferreira
 */

public class ClienteDAO extends GenericDAO<Cliente, Long> implements IClienteDAO {



  public ClienteDAO() {
    super();
  }

  @Override
  public Class<Cliente> getTipoClasse() {
    return Cliente.class;
  }

  @Override
  public void atualizarDados(Cliente entity, Cliente entityCadastrado) {
    entityCadastrado.setCidade(entity.getCidade());
    entityCadastrado.setCpf(entity.getCpf());
    entityCadastrado.setEnd(entity.getEnd());
    entityCadastrado.setEstado(entity.getEstado());
    entityCadastrado.setNome(entity.getNome());
    entityCadastrado.setNumero(entity.getNumero());
    entityCadastrado.setTel(entity.getTel());
  }
}
