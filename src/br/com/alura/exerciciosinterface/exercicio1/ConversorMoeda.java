package br.com.alura.exerciciosinterface.exercicio1;

public class ConversorMoeda implements ConversaoFinanceira{

    //Atributo que informa a cotação atual do Dólar
    private double cotacaoDolar;


    //  Methods implementados da interface ConversaoFinanceira
    //  São voids para eu poder criar toda a mensagem certinha

    //Constructor sem exigências
    public ConversorMoeda() {
    }

    //Constructor já exigindo a cotação do Dólar
    public ConversorMoeda(double cotacaoDolar) {
        this.cotacaoDolar = cotacaoDolar;
    }

    @Override
    public void converterDolarParaReal(double valor) {
        double valorConvertido = valor * cotacaoDolar;

        //Text Block imprimindo todas as infos da conversão
        System.out.printf("""
                \n----------------------------------
                        Dólar para Real
                ----------------------------------

                * Cotação atual do Dólar
                 $01,00 = R$%.2f
                
                 * Valor a ser convertido
                 $%.2f = R$%.2f
                ----------------------------------
                """,
                this.cotacaoDolar,
                valor,
                valorConvertido
                );
    }

    @Override
    public void converterRealParaDolar(double valor) {
        double valorConvertido = valor / cotacaoDolar;

        //Text Block imprimindo todas as infos da conversão
        System.out.printf("""
                \n----------------------------------
                        Real para Dólar
                ----------------------------------
                * Cotação atual do Dólar
                 $01,00 = R$%.2f
                
                 * Valor a ser convertido
                 R$%.2f = $%.2f
                ----------------------------------
                """,
                this.cotacaoDolar,
                valor,
                valorConvertido
                );
    }
}
