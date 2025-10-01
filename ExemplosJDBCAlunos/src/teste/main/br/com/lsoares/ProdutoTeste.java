package br.com.lsoares;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Before;
import org.junit.Test;


import br.com.lsoares.dao.IProdutoDAO;
import br.com.lsoares.dao.ProdutoDAO;
import br.com.lsoares.domain.Produto;

public class ProdutoTeste {
	
	private IProdutoDAO dao;


	@Before
	public void setup() throws Exception {
		dao = new ProdutoDAO();
		
		List<Produto> produtos = dao.buscarTodos();
		for (Produto produto : produtos) {
			dao.excluir(produto);
		}
	}
	
	@Test
	public void cadastrarTest() throws Exception {
		Produto produto = new Produto();
		produto.setCodigo("01");
		produto.setNome("Camisa");
		
		Integer qtdCad = dao.cadastrar(produto);
		assertTrue(qtdCad == 1);
		
		Produto produtoBD = dao.consultar(produto.getCodigo());
		assertNotNull(produtoBD);
		assertEquals(produto.getCodigo(), produtoBD.getCodigo());
		assertEquals(produto.getNome(), produtoBD.getNome());
		
		Integer qtdDel = dao.excluir(produtoBD);
		assertTrue(qtdDel == 1);
		
		Produto produtoExcluido = dao.consultar(produto.getCodigo());
		assertNull(produtoExcluido);
	}
	
	@Test
	public void buscarTodosTest() throws Exception {
		Produto produto1 = new Produto();
		produto1.setCodigo("01");
		produto1.setNome("Camisa");
		Integer countCad1 = dao.cadastrar(produto1);
		assertTrue(countCad1 == 1);
		
		Produto produto2 = new Produto();
		produto2.setCodigo("02");
		produto2.setNome("Teste");
		Integer countCad2 = dao.cadastrar(produto2);
		assertTrue(countCad2 == 1);
		
		List<Produto> list = dao.buscarTodos();
		assertNotNull(list);
		assertEquals(2, list.size());
	}
	
	@Test
	public void atualizarTest() throws Exception {
		Produto produto = new Produto();
		produto.setCodigo("01");
		produto.setNome("Camisa");
		Integer countCad = dao.cadastrar(produto);
		assertTrue(countCad == 1);
		

		Produto produtoBD = dao.consultar("01");
		assertNotNull(produtoBD);
		assertEquals(produto.getCodigo(), produtoBD.getCodigo());
		assertEquals(produto.getNome(), produtoBD.getNome());
		

		produtoBD.setCodigo("20");
		produtoBD.setNome("Tênis");
		Integer countUpdate = dao.atualizar(produtoBD);
		assertTrue(countUpdate == 1);
		

		Produto produtoBD1 = dao.consultar("01");
		assertNull(produtoBD1);
		

		Produto produtoBD2 = dao.consultar("20");
		assertNotNull(produtoBD2);
		assertEquals(produtoBD.getId(), produtoBD2.getId());
		assertEquals(produtoBD.getCodigo(), produtoBD2.getCodigo());
		assertEquals(produtoBD.getNome(), produtoBD2.getNome());
	}
}