package br.com.exemplo.produtos.web;

import br.com.exemplo.produtos.model.Produto;
import br.com.exemplo.produtos.service.ProdutoService;
import java.io.Serializable;
import java.util.List;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("produtoBean")
@ViewScoped
public class ProdutoBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Produto produto = new Produto();
    @Inject
    private ProdutoService service;
    private List<Produto> produtos;

    public String salvar() {
        try {
            service.salvar(produto);
            adicionarMensagem(FacesMessage.SEVERITY_INFO, "Sucesso", "Produto salvo com sucesso.");
            limparFormulario();
            carregarProdutos();
        } catch (IllegalArgumentException e) {
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Validacao", e.getMessage());
        } catch (RuntimeException e) {
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Erro", "Nao foi possivel salvar o produto.");
        }

        return null;
    }

    public String editar(Produto produtoSelecionado) {
        produto = new Produto(
                produtoSelecionado.getId(),
                produtoSelecionado.getNome(),
                produtoSelecionado.getPreco()
        );
        return null;
    }

    public String excluir(Produto produtoSelecionado) {
        try {
            service.excluir(produtoSelecionado);
            adicionarMensagem(FacesMessage.SEVERITY_INFO, "Sucesso", "Produto excluido com sucesso.");
            if (produto.getId() != null && produto.getId().equals(produtoSelecionado.getId())) {
                limparFormulario();
            }
            carregarProdutos();
        } catch (IllegalArgumentException e) {
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Validacao", e.getMessage());
        } catch (RuntimeException e) {
            adicionarMensagem(FacesMessage.SEVERITY_ERROR, "Erro", "Nao foi possivel excluir o produto.");
        }

        return null;
    }

    public String limpar() {
        limparFormulario();
        return null;
    }

    public List<Produto> getProdutos() {
        if (produtos == null) {
            carregarProdutos();
        }
        return produtos;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public boolean isEditando() {
        return produto != null && produto.getId() != null;
    }

    private void carregarProdutos() {
        produtos = service.listar();
    }

    private void limparFormulario() {
        produto = new Produto();
    }

    private void adicionarMensagem(FacesMessage.Severity severity, String resumo, String detalhe) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, resumo, detalhe));
    }
}
