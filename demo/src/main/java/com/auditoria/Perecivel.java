package com.auditoria;

import java.time.LocalDate;

public class Perecivel extends Produto {
    private String dataValidade;

    public Perecivel(String nome, double preco, int estoque, String dataValidade) {
        super(nome, preco, estoque);
        this.dataValidade = dataValidade;
    }

    public String getDataValidade() {
        return dataValidade;
    }
    public void setDataValidade(String dataValidade) {
        if(dataValidade == null || dataValidade.isEmpty()) {
            System.out.println("Data de validade não pode ser vazia. Valor não atualizado.");
            return;
        }
        this.dataValidade = dataValidade;
    }
    @Override
    public void vender(int quantidade) {
        if (quantidade < 0) {
            System.out.println("Quantidade inválida. Venda não realizada.");
            return;
        } else if (LocalDate.parse(dataValidade).isBefore(LocalDate.now())) {
            System.out.println("Produto " + getNome() + " está vencido. Não é possível vender.");
            return;
        } else if (quantidade <= getEstoque()) {
            super.vender(quantidade);
            System.out.println("Produto perecível vendido: " + getNome() + ", Quantidade: " + quantidade + ", Validade: " + dataValidade);
        } else {
            System.out.println("Estoque insuficiente para vender " + quantidade + " unidades de " + getNome());
        }
    }
}
        
    
    
    

