package br.com.alura.exerciciosinterface.exercicio6;

import br.com.alura.exerciciosinterface.exercicio5.FormaPagamento;

public class Servico implements Vendavel {

    private String nomeServico;
    private String nichoServico;
    private double precoFinal;

    // Constructors
    public Servico() {
    }

    public Servico(String nomeServico, String nichoServico) {
        this.nomeServico = nomeServico;
        this.nichoServico = nichoServico;
    }

    // Getters & Setters
    public String getNomeServico() {
        return nomeServico;
    }

    public void setNomeServico(String nomeServico) {
        this.nomeServico = nomeServico;
    }

    public String getNichoServico() {
        return nichoServico;
    }

    public void setNichoServico(String nichoServico) {
        this.nichoServico = nichoServico;
    }

    public double getPrecoFinal() {
        return precoFinal;
    }

    // Imprime informações e preço final
    public void imprimirInformacoes() {
        System.out.printf("""
                        =================================
                        # Serviço:
                          %s
                        
                        # Nicho:
                          %s
                        --------------------------------
                        * Preço
                           R$%.2f
                        =================================
                        """,
                this.getNomeServico(),
                this.getNichoServico(),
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
            alteracaoFormaPagamento = -10;

        } else if (formaPagamento == FormaPagamento.PIX) {
            alteracaoFormaPagamento = -10;

        } else if (formaPagamento == FormaPagamento.CARTAO) {
            alteracaoFormaPagamento = 2;
        }

        // Acréscimos conforme quantidade
        if (quantidade > quantidade) {
            alteracaoQuantidade = 12.25;

        } else if (quantidade >= quantidade) {
            alteracaoQuantidade = 3;

        } else if (quantidade == quantidade) {
            alteracaoQuantidade = 0;
        }

        // Soma das taxas e descontos
        taxasTotais = alteracaoFormaPagamento + alteracaoQuantidade;

        // Converte a porcentagem em valor monetário
        valorDescontoAcrescimo = valorTotal * (taxasTotais / 100);

        // Calcula e armazena o preço final no objeto
        precoCalculado = precoOriginal + valorDescontoAcrescimo;
        this.precoFinal = precoCalculado;

        return this.precoFinal;
    }
}