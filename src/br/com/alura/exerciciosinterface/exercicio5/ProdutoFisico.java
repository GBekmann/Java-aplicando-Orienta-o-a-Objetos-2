package br.com.alura.exerciciosinterface.exercicio5;

public class ProdutoFisico extends Comercializavel {
    private String fabricante;
    private String nicho;

    // GETTERS & SETTERS
    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getNicho() {
        return nicho;
    }

    public void setNicho(String nicho) {
        this.nicho = nicho;
    }

    //CONSTRUCTORS

    public ProdutoFisico() {
    }

    public ProdutoFisico(String nomeProduto) {
        super(nomeProduto);
    }

    public ProdutoFisico(String nomeProduto, String fabricante, String nicho) {
        super(nomeProduto);
        this.fabricante = fabricante;
        this.nicho = nicho;
    }

    public ProdutoFisico(String nomeProduto, double precoOriginal, double porcentagemTaxa, String fabricante, String nicho) {
        super(nomeProduto, precoOriginal, porcentagemTaxa);
        this.fabricante = fabricante;
        this.nicho = nicho;
    }

    // SUPERCLASSE
    @Override
    public void imprimirInformacoesProduto() {
        System.out.printf("""
                        =================================
                         # Produto:
                            %s
                        --------------------------------
                         # Nicho:
                            %s
                        
                         # Fabricante:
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
                this.getNicho(),
                this.getFabricante(),
                this.calcularPrecoFinal(FormaPagamento.DINHEIRO),
                calcularPrecoFinal(FormaPagamento.PIX),
                calcularPrecoFinal(FormaPagamento.CARTAO),
                this.getPorcentagemTaxa(),
                this.getValorPorcentagemCalculado());
    }
}