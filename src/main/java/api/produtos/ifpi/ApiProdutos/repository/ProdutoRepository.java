package api.produtos.ifpi.ApiProdutos.repository;

import api.produtos.ifpi.ApiProdutos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    // Desafio extra: produtos com estoque baixo (quantidade menor que 5)
    List<Produto> findByQuantidadeLessThan(Integer quantidade);

    // Desafio extra: busca por parte do nome ignorando maiúsculas/minúsculas
    List<Produto> findByNomeContainingIgnoreCase(String nome);
}