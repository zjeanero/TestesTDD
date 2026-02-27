package br.com.zjeanero.testes;

import org.junit.Assert;
import org.junit.Test;

import br.com.zjeanero.TesteCliente;

public class TesteClienteTest {

	@Test
	public void testeClasseCliente() {
		TesteCliente cli = new TesteCliente();
		cli.adicionarNome("Jean");
		cli.adicionarNome1("Jean");

		Assert.assertEquals("Jean", cli.getNome());
	}
}
