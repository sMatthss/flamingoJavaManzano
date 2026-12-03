package pagina25;

import java.util.Scanner;

//Exercício Ex07B - Conversão Fahrenheit para Celsius
//Ler uma temperatura em graus Fahrenheit e apresentá-la convertida em graus Celsius.

public class Ex07B {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a temperatura em graus Fahrenheit:");
        double fahrenheit = sc.nextDouble();

        double celsius = (fahrenheit - 32) * (5.0 / 9.0);

        System.out.println("Temperatura em Celsius: " + celsius);

    }

}
