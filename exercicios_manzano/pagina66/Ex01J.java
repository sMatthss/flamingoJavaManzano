package pagina66;

//Exercício Ex01J - Conversão Celsius para Fahrenheit de 10 em 10 (for)
//Apresentar conversão de 10°C até 100°C, de 10 em 10 graus.

public class Ex01J {
    static void main(String[] args) {

        for (int celsius = 10; celsius <= 100; celsius += 10) {
            double fahrenheit = (9.0 * celsius + 160.0) / 5.0;
            System.out.println(celsius + " °C = " + fahrenheit + " °F");
        }

    }

}