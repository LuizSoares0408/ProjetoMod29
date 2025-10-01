package br.com.lsoares;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import br.com.lsoares.dao.ClienteDAO;
import br.com.lsoares.dao.IClienteDAO;
import br.com.lsoares.domain.Cliente;

public class ClienteTest {
	
	private IClienteDAO dao;


	@Before
	public void setup() throws Exception {
		dao = new ClienteDAO();
		
		List<Cliente> clientes = dao.buscarTodos();
		for (Cliente cliente : clientes) {
			dao.excluir(cliente);
		}
	}
	
	@Test
	public void cadastrarTest() throws Exception {
		Cliente cliente = new Cliente();
		cliente.setCodigo("01");
		cliente.setNome("Luiz Soares");
		
		Integer qtdCad = dao.cadastrar(cliente);
		assertTrue(qtdCad == 1);
		
		Cliente clienteBD = dao.consultar(cliente.getCodigo());
		assertNotNull(clienteBD);
		assertEquals(cliente.getCodigo(), clienteBD.getCodigo());
		assertEquals(cliente.getNome(), clienteBD.getNome());
		
		Integer qtdDel = dao.excluir(clienteBD);
		assertTrue(qtdDel == 1);
		
		Cliente clienteExcluido = dao.consultar(cliente.getCodigo());
		assertNull(clienteExcluido);
	}
	
	@Test
	public void buscarTodosTest() throws Exception {
		Cliente cliente1 = new Cliente();
		cliente1.setCodigo("01");
		cliente1.setNome("Luiz Soares");
		Integer countCad1 = dao.cadastrar(cliente1);
		assertTrue(countCad1 == 1);
		
		Cliente cliente2 = new Cliente();
		cliente2.setCodigo("20");
		cliente2.setNome("Teste");
		Integer countCad2 = dao.cadastrar(cliente2);
		assertTrue(countCad2 == 1);
		
		List<Cliente> list = dao.buscarTodos();
		assertNotNull(list);
		assertEquals(2, list.size());
	}
	
	@Test
	public void atualizarTest() throws Exception {
		Cliente cliente = new Cliente();
		cliente.setCodigo("01");
		cliente.setNome("Luiz Soares");
		Integer countCad = dao.cadastrar(cliente);
		assertTrue(countCad == 1);
		

		Cliente clienteBD = dao.consultar("01");
		assertNotNull(clienteBD);
		assertEquals(cliente.getCodigo(), clienteBD.getCodigo());
		assertEquals(cliente.getNome(), clienteBD.getNome());
		

		clienteBD.setCodigo("20");
		clienteBD.setNome("Felipe Souza");
		Integer countUpdate = dao.atualizar(clienteBD);
		assertTrue(countUpdate == 1);
		

		Cliente clienteBD1 = dao.consultar("01");
		assertNull(clienteBD1);
		

		Cliente clienteBD2 = dao.consultar("20");
		assertNotNull(clienteBD2);
		assertEquals(clienteBD.getId(), clienteBD2.getId());
		assertEquals(clienteBD.getCodigo(), clienteBD2.getCodigo());
		assertEquals(clienteBD.getNome(), clienteBD2.getNome());
	}
}
