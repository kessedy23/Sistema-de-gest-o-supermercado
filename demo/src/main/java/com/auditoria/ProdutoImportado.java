package com.auditoria;

public class ProdutoImportado extends Produto {
    private float taxaImportacao;
    public ProdutoImportado(String nome, double preco, int estoque, float taxaImportacao) {
        super(nome, preco, estoque);
        this.taxaImportacao = taxaImportacao;
    }
    public float getTaxaImportacao() {
        return taxaImportacao;
    }
    public void setTaxaImportacao(float taxaImportacao) {
        if(taxaImportacao < 0) {
            System.out.println("Taxa de importação não pode ser negativa. Valor não atualizado.");
            return;
        }
        this.taxaImportacao = taxaImportacao;
    }
    @Override
    public void vender(int quantidade) {
        double precoTotal = (getPreco() + taxaImportacao) * quantidade;
        if (quantidade < 0) {
            System.out.println("Quantidade inválida. Venda não realizada.");
            return;
        } else if (quantidade <= getEstoque()) {
            super.vender(quantidade);
            System.out.println("Produto importado vendido: " + getNome() + ", Quantidade: " + quantidade + ", Preço total: " + precoTotal);
        } else {
            System.out.println("Estoque insuficiente para vender " + quantidade + " unidades de " + getNome());
        }
    }
}
