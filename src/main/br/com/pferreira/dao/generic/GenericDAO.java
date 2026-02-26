package br.com.pferreira.dao.generic;

import br.com.pferreira.anotacao.ITipoChave;
import br.com.pferreira.dao.IPersistente;
import br.com.pferreira.exception.TipoChaveNaoEncontradaException;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Pedro Ferreira
 */

public abstract class GenericDAO<T extends IPersistente, E extends Serializable> implements IGenericDAO<T, E> {


  private SingletonMap singletonMap;

  public abstract Class<T> getTipoClasse();

  public abstract void atualizarDados(T entity, T entityCadastrado);

  public GenericDAO() {
    this.singletonMap = SingletonMap.getInstance();
  }

  public E getChave(T entity) throws TipoChaveNaoEncontradaException {
    Field[] fields = entity.getClass().getDeclaredFields();
    E returnValue = null;
    for (Field field : fields) {
      if (field.isAnnotationPresent(ITipoChave.class)) {
        ITipoChave tipoChave = field.getAnnotation(ITipoChave.class);
        String nomeMetodo = tipoChave.value();
        try {
          Method method = entity.getClass().getMethod(nomeMetodo);
          returnValue = (E) method.invoke(entity);
          return returnValue;
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
          //Criar exception de negócio TipoChaveNaoEncontradaException
          e.printStackTrace();
          throw new TipoChaveNaoEncontradaException("Chave principal do objeto " + entity.getClass() + " não encontrada", e);
        }
      }
    }
    if (returnValue == null) {
      String msg = "Chave principal do objeto " + entity.getClass() + " não encontrada";
      System.out.println("**** ERRO ****" + msg);
      throw new TipoChaveNaoEncontradaException(msg);
    }
    return null;
  }

  @Override
  public Boolean cadastrar(T entity) throws TipoChaveNaoEncontradaException {
    //Map<Long, T> mapaInterno = this.map.get(getTipoClasse());
    Map<E, T> mapaInterno = getMapa();
    E chave = getChave(entity);
    if (mapaInterno.containsKey(chave)) {
      return false;
    }

    mapaInterno.put(chave, entity);
    return true;
  }

  private Map<E, T> getMapa() {
    Map<E, T> mapaInterno = (Map<E, T>) this.singletonMap.getMap().get(getTipoClasse());
    if (mapaInterno == null) {
      mapaInterno = new HashMap<>();
      this.singletonMap.getMap().put(getTipoClasse(), mapaInterno);
    }
    return mapaInterno;
  }

  @Override
  public void excluir(E valor) {
    //Map<Long, T> mapaInterno = this.map.get(getTipoClasse());
    Map<E, T> mapaInterno = getMapa();
    T objetoCadastrado = mapaInterno.get(valor);
    if (objetoCadastrado != null) {
      mapaInterno.remove(valor, objetoCadastrado);
    }
  }

  @Override
  public void alterar(T entity) throws TipoChaveNaoEncontradaException {
    Map<E, T> mapaInterno = getMapa();
    E chave = getChave(entity);
    T objetoCadastrado = mapaInterno.get(chave);
    if (objetoCadastrado != null) {
      atualizarDados(entity, objetoCadastrado);
    }
  }

  @Override
  public T consultar(E valor) {
    //Map<Long, T> mapaInterno = this.map.get(getTipoClasse());
    Map<E, T> mapaInterno = getMapa();
    return mapaInterno.get(valor);
  }

  @Override
  public Collection<T> buscarTodos() {
    Map<E, T> mapaInterno = getMapa();
    return mapaInterno.values();
  }


}


