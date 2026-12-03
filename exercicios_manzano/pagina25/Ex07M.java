package pagina25;

import java.util.Scanner;

//Exercício Ex07M - Quadrado da soma
//Ler três valores (A, B e C) e apresentar como resultado final o quadrado da soma dos três valores.

public class Ex07M {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor de A:");
        double valorA = sc.nextDouble();

        System.out.println("Digite o valor de B:");
        double valorB = sc.nextDouble();

        System.out.println("Digite o valor de C:");
        double valorC = sc.nextDouble();

        double soma = valorA + valorB + valorC;
        double quadradoSoma = soma * soma;

        System.out.println("Quadrado da soma: " + quadradoSoma);

    }

}