package api.produtos.ifpi.ApiProdutos.impl;

import api.produtos.ifpi.ApiProdutos.model.Produto;
import api.produtos.ifpi.ApiProdutos.repository.ProdutoRepository;
import api.produtos.ifpi.ApiProdutos.services.ProdutoServices;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProdutoImpl implements ProdutoServices {

    private final ProdutoRepository repository;

    public ProdutoImpl(ProdutoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Produto> listar() {
        return repository.findAll();
    }

    @Override
    public Produto cadastrar(Produto produto) {
        return repository.save(produto);
    }

    @Override
    public Produto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
    }

    @Override
    public Produto atualizar(Long id, Produto dadosNovos) {
        Produto existente = buscarPorId(id);

        existente.setNome(dadosNovos.getNome());
        existente.setCategoria(dadosNovos.getCategoria());
        existente.setPreco(dadosNovos.getPreco());
        existente.setDestaque(dadosNovos.getDestaque());
        existente.setQuantidade(dadosNovos.getQuantidade());
        existente.setMarca(dadosNovos.getMarca());
        existente.setModelo(dadosNovos.getModelo());

        return repository.save(existente);
    }

    @Override
    public void excluir(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado para exclusão");
        }
        repository.deleteById(id);
    }

    @Override
    public List<Produto> listarEstoqueBaixo() {
        return repository.findByQuantidadeLessThan(5);
    }

    @Override
    public List<Produto> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }
}