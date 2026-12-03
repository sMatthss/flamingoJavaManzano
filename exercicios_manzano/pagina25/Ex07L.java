package pagina25;

import java.util.Scanner;

//Exercício Ex07L - Soma dos quadrados
//Ler três valores (A, B e C) e apresentar como resultado final a soma dos quadrados dos três valores.

public class Ex07L {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor de A:");
        double valorA = sc.nextDouble();

        System.out.println("Digite o valor de B:");
        double valorB = sc.nextDouble();

        System.out.println("Digite o valor de C:");
        double valorC = sc.nextDouble();

        double somaQuadrados = (valorA * valorA) + (valorB * valorB) + (valorC * valorC);

        System.out.println("Soma dos quadrados: " + somaQuadrados);

    }

}