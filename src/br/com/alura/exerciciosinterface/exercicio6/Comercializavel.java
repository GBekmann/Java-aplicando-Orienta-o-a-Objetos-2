package br.com.alura.exerciciosinterface.exercicio6;

import br.com.alura.exerciciosinterface.exercicio5.FormaPagamento;

public class Comercializavel implements Vendavel {
    private String nome;
    private String tipo;
    private double precoOriginal;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecoOriginal() {
        return precoOriginal;
    }

    public void setPrecoOriginal(double precoOriginal) {
        this.precoOriginal = precoOriginal;
    }

    @Override
    public double calcularPrecoTotal(int quantidade, double preco, FormaPagamento formaPagamento) {
        double precoFinal = 0;

        if (formaPagamento == FormaPagamento.DINHEIRO){
            precoFinal = precoOriginal;
        } else if (formaPagamento == FormaPagamento.PIX){
            precoFinal = precoOriginal;
        } else if (formaPagamento == FormaPagamento.CARTAO){
            precoFinal = precoOriginal;
        }
        return precoFinal;
    }
}
