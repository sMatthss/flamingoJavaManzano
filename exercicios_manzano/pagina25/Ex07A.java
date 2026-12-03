package pagina25;

import java.util.Scanner;

//Exercício 07A - Conversão Celsius para Fahrenheit
//Ler uma temperatura em graus Celsius e apresentá-la convertida em graus Fahrenheit.

public class Ex07A {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a temperatura em graus Celsius:");
        double celsius = sc.nextDouble();

        double fahrenheit = (9 * celsius + 160) / 5;

        System.out.println("Temperatura em Fahrenheit: " + fahrenheit);

    }

}
