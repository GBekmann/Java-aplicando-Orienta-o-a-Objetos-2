package br.com.alura.exerciciosinterface.exercicio2;

public class CalculadoraSalaRetangular implements CalculoGeometrico{
    @Override
    public void calcularArea(double altura, double largura) {
        double area = largura * altura;

        System.out.printf("""
                \n----------------------------------
                        Cálculo de Área
                ----------------------------------
                * Altura *
                 %.2f

                * Largura *
                 %.2f
                
                # Área #
                 %.2f
                ----------------------------------
                """, altura, largura, area);
    }

    @Override
    public void calcularPerimetro(double altura, double largura) {
        double perimetro = 2 * (largura + altura);

        System.out.printf("""
                \n----------------------------------
                        Cálculo de Perímetro
                ----------------------------------
                * Altura *
                 %.2f
                * Largura *
                 %.2f
                
                # Perímetro #
                 %.2f
                ----------------------------------
                """, altura, largura, perimetro);
    }
}
