package br.com.alura.exerciciosinterface.exercicio6;

import br.com.alura.exerciciosinterface.exercicio5.FormaPagamento;

public class Produto implements Vendavel {
    private String nomeProduto;
    private String nichoProduto;
    private double precoFinal;


    //Constructors

    public Produto() {
    }

    public Produto(String nomeProduto, String nichoProduto) {
        this.nomeProduto = nomeProduto;
        this.nichoProduto = nichoProduto;
    }


    //Getters & Setters
    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getNichoProduto() {
        return nichoProduto;
    }

    public void setNichoProduto(String nichoProduto) {
        this.nichoProduto = nichoProduto;
    }

    public double getPrecoFinal() {
        return precoFinal;
    }

    public void imprimirInformacoes() {
        System.out.printf("""
                        =================================
                         # %s:
                           %s
                        
                         # Nicho:
                           %s
                        --------------------------------
                         * Preço
                            R$%.2f
                        =================================
                        """,
                this.getClass().getSimpleName(),
                this.getNomeProduto(),
                this.getNichoProduto(),
                this.precoFinal
        );
    }

    @Override
    public double calcularPrecoTotal(FormaPagamento formaPagamento, double precoOriginal, int quantidade) {

        // Variáveis internas
        double valorTotal = precoOriginal * quantidade;
        double precoCalculado = valorTotal;
        double alteracaoQuantidade = 0;
        double alteracaoFormaPagamento = 0;
        double taxasTotais = 0;
        double valorDescontoAcrescimo = 0;

        // Taxas conforme forma de pagamento
        if (formaPagamento == FormaPagamento.DINHEIRO) {
            alteracaoFormaPagamento = -6;

        } else if (formaPagamento == FormaPagamento.PIX) {
            alteracaoFormaPagamento = -10;

        } else if (formaPagamento == FormaPagamento.CARTAO) {
            alteracaoFormaPagamento = 5;
        }

        // Descontos conforme quantidade
        if (quantidade > 12) {
            alteracaoQuantidade = -8.5;

        } else if (quantidade >= 5) {
            alteracaoQuantidade = -4;

        } else if (quantidade == 1) {
            alteracaoQuantidade = 0;
        }

        // Soma das taxas e descontos
        taxasTotais = alteracaoFormaPagamento + alteracaoQuantidade;

        // Conversão da porcentagem em valor
        valorDescontoAcrescimo = valorTotal * (taxasTotais / 100);

        // Calcula e armazena o preço final
        precoCalculado = valorTotal + valorDescontoAcrescimo;
        this.precoFinal = precoCalculado;

        return this.precoFinal;
    }
}
