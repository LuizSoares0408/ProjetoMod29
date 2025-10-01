package br.com.lsoares.dao;

import java.util.List;

import br.com.lsoares.domain.Cliente;
import br.com.lsoares.domain.Produto;

public interface IProdutoDAO {
	
	public Integer cadastrar(Produto produto) throws Exception;
	
	public Integer atualizar(Produto produto) throws Exception;
	
	public Produto consultar(String codigo) throws Exception;
	
	public List<Produto> buscarTodos() throws Exception;

	public Integer excluir(Produto produto) throws Exception;
}
