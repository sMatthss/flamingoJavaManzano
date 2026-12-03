package pagina41;

import java.util.Scanner;

//Exercício Ex04I - Par ou ímpar
//Ler um número inteiro e apresentar uma mensagem informando se o número é par ou ímpar.

public class Ex04I {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número inteiro:");
        int numero = sc.nextInt();

        if (numero % 2 == 0) {
            System.out.println("O número é PAR.");
        } else {
            System.out.println("O número é ÍMPAR.");
        }

    }

}