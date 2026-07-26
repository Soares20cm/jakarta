package br.com.exemplo.produtos.repository;

import br.com.exemplo.produtos.model.Produto;
import java.io.Serializable;
import java.util.List;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@ApplicationScoped
public class ProdutoRepository implements Serializable {

    private static final long serialVersionUID = 1L;

    @PersistenceContext(unitName = "conexaoPUPostgres")
    private EntityManager em;

    public Produto salvar(Produto produto) {
        if (produto.getId() == null) {
            em.persist(produto);
            return produto;
        }

        return em.merge(produto);
    }

    public List<Produto> listarTodos() {
        return em.createQuery(
                "select p from Produto p order by p.id desc",
                Produto.class
        ).getResultList();
    }

    public void excluir(Long id) {
        Produto produto = em.find(Produto.class, id);
        if (produto != null) {
            em.remove(produto);
        }
    }
}
