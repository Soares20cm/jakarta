package br.com.exemplo.produtos.service;

import br.com.exemplo.produtos.model.Produto;
import br.com.exemplo.produtos.repository.ProdutoRepository;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ProdutoService implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private ProdutoRepository repository;

    @Transactional
    public Produto salvar(Produto produto) {
        validar(produto);
        produto.setNome(produto.getNome().trim());
        return repository.salvar(produto);
    }

    public List<Produto> listar() {
        return repository.listarTodos();
    }

    @Transactional
    public void excluir(Produto produto) {
        if (produto == null || produto.getId() == null) {
            throw new IllegalArgumentException("Selecione um produto valido para excluir.");
        }

        repository.excluir(produto.getId());
    }

    private void validar(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Informe os dados do produto.");
        }

        if (produto.getNome() == null || produto.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto nao pode ser vazio.");
        }

        if (produto.getPreco() == null || produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O preco do produto deve ser maior que zero.");
        }
    }
}
