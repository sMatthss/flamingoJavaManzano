package pagina46;

//Exercício Ex01H - Conversão Celsius para Fahrenheit de 10 em 10 (while)
//Apresentar conversão de 10°C até 100°C, de 10 em 10 graus.

public class Ex01H {
    static void main(String[] args) {

        int celsius = 10;

        while (celsius <= 100) {
            double fahrenheit = (9.0 * celsius + 160.0) / 5.0;
            System.out.println(celsius + " °C = " + fahrenheit + " °F");
            celsius += 10;
        }

    }

}