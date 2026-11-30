package br.com.alura.exerciciosinterface.exercicio3;

public class TabuadaMultiplicacao implements Tabuada{

    @Override
    public void mostrarTabuada(int numero) {

        System.out.printf("""
                ----------------------------------
                        Tabuada do %d
                ----------------------------------
                """, numero);

        for (int i = 1; i <= 10; i++){
            System.out.println(" " + numero + " x " + i + " = " + (numero * i));
        }
        System.out.println("----------------------------------");
    }
}
