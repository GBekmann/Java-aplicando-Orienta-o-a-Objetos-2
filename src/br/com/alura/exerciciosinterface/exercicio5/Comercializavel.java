package br.com.alura.exerciciosinterface.exercicio5;

public class Comercializavel implements Calculavel{
    private String nomeProduto;
    private double precoOriginal; //Preço original é atributo da superclasse para acesso da interface e possíveis manipulações e leituras com o valor.
    private double porcentagemTaxa; //Porcentagem Taxa é um atributo da Superclasse. a interface acessa essa porcentagem para os calculos
    private double valorPorcentagemCalculado;

    //CONSTRUCTORS
    public Comercializavel() {
    }

    public Comercializavel(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public Comercializavel(String nomeProduto, double precoOriginal, double porcentagemTaxa) {
        this.nomeProduto = nomeProduto;
        this.precoOriginal = precoOriginal;
        this.porcentagemTaxa = porcentagemTaxa;
    }


    //GETTERS & SETTERS
    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public double getPrecoOriginal() {
        return precoOriginal;
    }

    public void setPrecoOriginal(double precoOriginal) {
        this.precoOriginal = precoOriginal;
    }

    public double getPorcentagemTaxa() {
        return porcentagemTaxa;
    }

    public void setPorcentagemTaxa(int porcentagemTaxa) {
        this.porcentagemTaxa = porcentagemTaxa;
    }


    /**
     * Calcula o valor monetário correspondente à porcentagem informada.
     *
     * <p>Exemplo:</p>
     *
     * <ul>
     *   <li>Preço: R$325,00</li>
     *   <li>Taxa: 5%</li>
     *   <li>Resultado: R$16,25</li>
     * </ul>
     *
     * <p>O method {@code calcularPrecoFinal()} utiliza este valor para
     * aplicar descontos (PIX) ou acréscimos (CARTAO) no preço original.</p>
     *
     * @return valor monetário da porcentagem aplicada sobre o preço do produto.
     */
     public double getValorPorcentagemCalculado() {
        this.valorPorcentagemCalculado = this.precoOriginal * (this.porcentagemTaxa / 100);
        return valorPorcentagemCalculado;
    }


    @Override
    public double calcularPrecoFinal(FormaPagamento formaPagamento) {
        double precoFinal = 0;

        /*A porcentagem de X% de algum valor é o valor * (Porcentagem /100).
            10% = 0,1
            5% = 0,05
            35% = 0,35

          Separei esse cálculo do bloco condicional para informar
          apenas a porcentagem desejada. Após converter o percentual
          para um valor monetário, o código apenas decide se deve
          aplicar um desconto (DINHEIRO) ou um acréscimo (CARTAO).
       */

        if (formaPagamento == FormaPagamento.DINHEIRO){
            precoFinal = precoOriginal;
        } else if (formaPagamento == FormaPagamento.PIX){
            precoFinal = precoOriginal - this.getValorPorcentagemCalculado();
        } else if (formaPagamento == FormaPagamento.CARTAO){
            precoFinal = precoOriginal + this.getValorPorcentagemCalculado();
        }
        return precoFinal;
    }

    /**Imprime as informações*/
    public void imprimirInformacoesProduto(){

        System.out.printf("""
                =================================
                 # Produto:
                    %s
                --------------------------------
                 * Preço Original (Dinheiro)
                    R$%.2f

                 * Preço Pix
                    R$%.2f

                 * Preço Cartão
                    R$%.2f
                    
                Porcentagem de %.1f%%
                Valor da porcentagem R$%.2f
                --------------------------------
                """,
                this.getNomeProduto(),
                this.calcularPrecoFinal(FormaPagamento.DINHEIRO),
                calcularPrecoFinal(FormaPagamento.PIX),
                calcularPrecoFinal(FormaPagamento.CARTAO),
                this.getPorcentagemTaxa(),
                this.getValorPorcentagemCalculado());
    };



    /*  # CURIOSIDADE NESTE EXERCÍCIO #

    ** Sobre a interface **

        Implementei ela na SuperClasse. Fiz o Override dela nas SubClasses. (Posso alterar comportamentos de interfaces por meio da herança)

    ** Sobre o uso do ENUM FormaPagamento **

        Utilizei um enum porque as formas de pagamento representam
        um conjunto fixo e conhecido de opções (DINHEIRO, PIX e CARTAO).

        O enum evita erros de digitação que poderiam ocorrer ao usar
        Strings, além de tornar o código mais seguro e legível.

        Exemplo:
        FormaPagamento.CARTAO

        Em vez de:
        "cartao", "Cartao", "CARTAO", etc.

        Também facilita a manutenção do código caso novas formas de
        pagamento sejam adicionadas futuramente.
*/

}
