package com.auditoria;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Arroz", 10.0, 100);
        Perecivel p2 = new Perecivel("Leite", 5.0, 50, "2024-12-31");
        ProdutoImportado p3 = new ProdutoImportado("Chocolate", 20.0, 30, 5.0f);
        Produto p4 = new Produto("chocolate", 20.0, 30);

        
        Venda venda = new Venda();
        venda.processarVenda(p1, 10);
        venda.processarVenda(p2, 5);
        venda.processarVenda(p3, 3);
        venda.processarVenda(p4, 3);
    }
}