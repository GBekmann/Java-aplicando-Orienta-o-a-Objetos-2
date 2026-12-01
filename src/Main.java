import br.com.alura.exerciciosinterface.exercicio1.*;
import br.com.alura.exerciciosinterface.exercicio2.*;
import br.com.alura.exerciciosinterface.exercicio3.*;
import br.com.alura.exerciciosinterface.exercicio4.*;
import br.com.alura.exerciciosinterface.exercicio5.*;
import br.com.alura.exerciciosinterface.exercicio6.*;


public class Main {
    public static void main(String[] args) {

        //Exercício 1 - ConversorMoeda
        /*
            Criar a classe ConversorMoeda que implementa a interface ConversaoFinanceira.

            Requisitos:
            - Implementar o method converterDolarParaReal().
            - Receber um valor em dólar como parâmetro.
            - Converter o valor para reais.
        */

        System.out.println("""
                - - - - - - - - - - - - - - - - - -
                # Exercício 1 - Conversor de Moeda
                - - - - - - - - - - - - - - - - - -
                """);
        //Inseri a cotação atual do Dólar ali como parameter
        ConversorMoeda conversorMoeda = new ConversorMoeda(5.40);
        //Convertendo R$50 em Dólares
        conversorMoeda.converterRealParaDolar(50);
        //Convertendo $25 em Reais
        conversorMoeda.converterDolarParaReal(25);

        //Exercício 2 - CalculadoraSalaRetangular
        /*
            Criar a classe CalculadoraSalaRetangular que implementa a interface CalculoGeometrico.

            Requisitos:
            - Implementar o method calcularArea().
            - Implementar o method calcularPerimetro().
            - Receber altura e largura como parâmetros.
            - Calcular a área e o perímetro de uma sala retangular.
        */

        System.out.println("""
                \n\n- - - - - - - - - - - - - - - - - -
                # Exercício 2 - Sala Retangular
                - - - - - - - - - - - - - - - - - -
                """);

        CalculadoraSalaRetangular calculaSalaTeste = new CalculadoraSalaRetangular();
        calculaSalaTeste.calcularArea(50, 85);
        calculaSalaTeste.calcularPerimetro(50, 85);


        //Exercício 3 - Tabuada
        /*
            Criar a classe TabuadaMultiplicacao que implementa a interface Tabuada.

            Requisitos:
            - Implementar o method mostrarTabuada().
            - Receber um número como parâmetro.
            - Exibir a tabuada do número informado.
        */

        System.out.println("""
                \n\n- - - - - - - - - - - - - - - - - -
                # Exercício 3  
                      Tabuada de multiplicação
                - - - - - - - - - - - - - - - - - -
                """);

        TabuadaMultiplicacao tabuadaTeste = new TabuadaMultiplicacao();
        tabuadaTeste.mostrarTabuada(5);


        //Exercício 4 - ConversorTemperatura
        /*
            Criar a interface ConversorTemperatura.

            Métodos:
            - celsiusParaFahrenheit()
            - fahrenheitParaCelsius()

            Criar a classe ConversorTemperaturaPadrao que implementa a interface.

            Requisitos:
            - Aplicar as fórmulas de conversão.
            - Exibir os resultados das conversões.
        */

        System.out.println("""
                \n\n- - - - - - - - - - - - - - - - - -
                # Exercício 4  
                      Conversão de temperatura
                - - - - - - - - - - - - - - - - - -
                """);

        ConversorTemperaturaPadrao conversorDeTemperatura = new ConversorTemperaturaPadrao();

        conversorDeTemperatura.celsiusParaFahrenheit(25);
        conversorDeTemperatura.fahrenheitParaCelsius(77);


        //Exercício 5 - Calculavel
        /*
            Criar a interface Calculavel.

            Method:
            - double calcularPrecoFinal()

            Implementar a interface nas classes:
            - Livro
            - ProdutoFisico

            Requisitos:
            - Retornar o preço final.
            - Considerar descontos ou taxas adicionais conforme a regra de cada classe.
        */

        System.out.println("""
                \n\n- - - - - - - - - - - - - - - - - -
                # Exercício 5
                      Calculável
                - - - - - - - - - - - - - - - - - -
                """);


        //Polimorfismo, chamei um produto ProdutoFisico
        Comercializavel brinquedoMattel = new ProdutoFisico("Brinquedo Max Steel", 59,10, "Mattel", "Brinquedos Infantis");
        brinquedoMattel.imprimirInformacoesProduto();

        System.out.println("\n\n");

        //Polimorfismo, chamei um produto Livro
        Livro theAlchemist = new Livro("Livro 'O Alquimista", 30, 12, "Paulo Coelho", 287);
        theAlchemist.imprimirInformacoesProduto();
        System.out.println("\n\n");


        //Exercício 6 - Vendavel
        /*
            Criar a interface Vendavel.

            Requisitos:
            - Calcular o preço total com base na quantidade comprada.
            - Aplicar descontos quando necessário.

            Implementar a interface nas classes:
            - Produto
            - Servico

            Cada classe deve possuir sua própria lógica de cálculo de preço.
        */

        System.out.println("\n\n\n Imprimindo resultados exercicio 6 para teste \n");

        Produto produtoTeste = new Produto();
        produtoTeste.setNomeProduto("Teclado gamer");
        produtoTeste.setNichoProduto("Periféricos computador");
        produtoTeste.calcularPrecoTotal(FormaPagamento.DINHEIRO, 325, 1);
        produtoTeste.imprimirInformacoes();

        System.out.println("\n SE 6 QUANTIDADES\n");
        produtoTeste.calcularPrecoTotal(FormaPagamento.DINHEIRO, 325, 6);
        produtoTeste.imprimirInformacoes();

        System.out.println("\n\n");

        Servico servicoTeste = new Servico();
        servicoTeste.setNomeServico("Formatação e higienização");
        servicoTeste.setNichoServico("Manutenção de eletrônico");
        servicoTeste.calcularPrecoTotal(FormaPagamento.DINHEIRO, 182, 3);
        servicoTeste.imprimirInformacoes();
    }
}