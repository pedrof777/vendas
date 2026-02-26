package br.com.pferreira.anotacao;

import java.lang.annotation.*;

/**
 * @author Pedro Ferreira
 */
@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ITipoChave {
  String value();
}
