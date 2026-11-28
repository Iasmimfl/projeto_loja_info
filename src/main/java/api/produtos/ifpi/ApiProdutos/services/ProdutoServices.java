package api.produtos.ifpi.ApiProdutos.services;

import api.produtos.ifpi.ApiProdutos.model.Produto;
import java.util.List;

public interface ProdutoServices {
    List<Produto> listar();
    Produto cadastrar(Produto produto);
    Produto buscarPorId(Long id);
    Produto atualizar(Long id, Produto produtoAtualizado);
    void excluir(Long id);
    List<Produto> listarEstoqueBaixo();
    List<Produto> buscarPorNome(String nome);
}