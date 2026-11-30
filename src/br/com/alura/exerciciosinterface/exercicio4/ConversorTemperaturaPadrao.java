package br.com.alura.exerciciosinterface.exercicio4;

public class ConversorTemperaturaPadrao implements ConversorTemperatura{

    /*

        FÓRMULAS

      |     Celsius → Fahrenheit
      |         F = (C × 9/5) + 32
        --------------------------------
      |      Fahrenheit → Celsius
      |          C = (F − 32) × 5/9

     */


    @Override
    public void celsiusParaFahrenheit(double temperaturaEmCelsius) {
        double conversaoParaFahrenheit = (temperaturaEmCelsius * 9 /5)  + 32;
        System.out.printf("""
                =================================
                    Celsius ===> Fahrenheit
                =================================
                Temperatura em Celsius
                 %.1f°C
                 
                Conversão para Fahrenheits
                 %.1f°F
                 
                """, temperaturaEmCelsius, conversaoParaFahrenheit);
    }

    @Override
    public void fahrenheitParaCelsius(double temperaturaEmFahrenheit) {
        double conversaoParaCelsius = (temperaturaEmFahrenheit - 32) * 5 / 9;
        System.out.printf("""
                =================================
                    Fahrenheit ===> Celsius
                =================================
                Temperatura em Fahrenheits
                 %.1f°F
                
                Conversão para Celsius
                 %.1f°C

                """, temperaturaEmFahrenheit, conversaoParaCelsius);
    }

}
