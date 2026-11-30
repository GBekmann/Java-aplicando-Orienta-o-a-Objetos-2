package br.com.alura.exerciciosinterface.exercicio6;

import br.com.alura.exerciciosinterface.exercicio5.FormaPagamento;

public interface Vendavel {

    double calcularPrecoTotal(int quantidade, double preco, FormaPagamento formaPagamento);
}
