package br.com.pferreira;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

/**
 * @author Pedro Ferreira
 */
@RunWith(Suite.class)
@Suite.SuiteClasses({ClienteServiceTest.class, ClienteDAOTest.class,
ProdutoDAOTest.class, ProdutoServiceTest.class,
VendaDAOTest.class})
public class AllTests {
}
