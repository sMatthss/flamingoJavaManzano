package pagina41;

import java.util.Scanner;

//Exercício Ex04A - Diferença do maior pelo menor
//Ler dois valores numéricos inteiros e apresentar o resultado da diferença do maior pelo menor valor.

public class Ex04A {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro número inteiro:");
        int valorA = sc.nextInt();

        System.out.println("Digite o segundo número inteiro:");
        int valorB = sc.nextInt();

        int diferenca;
        if (valorA > valorB) {
            diferenca = valorA - valorB;
        } else {
            diferenca = valorB - valorA;
        }

        System.out.println("Diferença do maior pelo menor: " + diferenca);

    }

}