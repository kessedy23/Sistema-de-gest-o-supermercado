package com.auditoria;

public class Produto {
    private String nome;
    private double preco;
    private int estoque;

    public Produto(String n, double p, int e) {
        this.nome = n;
        this.preco = p;
        this.estoque = e;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        if(nome == null || nome.isEmpty()) {
            System.out.println("Nome do produto não pode ser vazio. Valor não atualizado.");
            return;
        }
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        if(preco <= 0) {
            System.out.println("Preço não pode ser negativo. Valor não atualizado.");
            return;
        }
        this.preco = preco;
    }

    public int getEstoque() {
        return estoque;
    }

    public void adicionarEstoque(int quantidade) {
        if(quantidade <= 0) {
            System.out.println("Quantidade invalida. Estoque não atualizado.");
            return;
        }
        estoque += quantidade;
        System.out.println("Estoque atualizado: " + estoque + " unidades de " + nome);
    }
    public void vender(int quantidade) {
        if (quantidade < 0) {
            System.out.println("Quantidade inválida. Venda não realizada.");
            return;
        } else if (quantidade <= getEstoque()) {
            estoque -= quantidade;
            System.out.println("Venda realizada: " + quantidade + " unidades de " + nome + "Valor total: " + (preco * quantidade));
        } else {
            System.out.println("Estoque insuficiente para vender " + quantidade + " unidades de " + nome);
        }
    }

}
