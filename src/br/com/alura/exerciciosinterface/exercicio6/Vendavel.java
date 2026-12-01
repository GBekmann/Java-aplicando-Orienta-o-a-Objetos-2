package br.com.alura.exerciciosinterface.exercicio6;

import br.com.alura.exerciciosinterface.exercicio5.FormaPagamento;

public interface Vendavel {
    double calcularPrecoTotal(FormaPagamento formaPagamento, double precoOriginal, int quantidade);
}
