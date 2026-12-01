package br.com.alura.exerciciosinterface.exercicio5;

public class Livro extends Comercializavel {
    private int numeroPaginas;
    private String autor;

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

// CONSTRUCTORS

    public Livro() {
    }

    public Livro(String nomeProduto) {
        super(nomeProduto);
    }

    public Livro(String nomeProduto, String autor,  int numeroPaginas) {
        super(nomeProduto);
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    public Livro(
            String nomeProduto,
            double precoOriginal,
            double porcentagemTaxa,
            String autor,
            int numeroPaginas
    ) {

        super(nomeProduto, precoOriginal, porcentagemTaxa);
        this.numeroPaginas = numeroPaginas;
        this.autor = autor;
    }

    // SUPERCLASSE
    @Override
    public void imprimirInformacoesProduto() {
        System.out.printf("""
                        =================================
                         # Produto:
                            %s
                        --------------------------------
                         # N° de Páginas:
                            %d
                        
                         # Autor:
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
                this.getNumeroPaginas(),
                this.getAutor(),
                this.calcularPrecoFinal(FormaPagamento.DINHEIRO),
                calcularPrecoFinal(FormaPagamento.PIX),
                calcularPrecoFinal(FormaPagamento.CARTAO),
                this.getPorcentagemTaxa(),
                this.getValorPorcentagemCalculado());
    }
}