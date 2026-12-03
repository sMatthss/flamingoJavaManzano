package pagina41;

import java.util.Scanner;

//Exercício Ex04B - Módulo de um número
//Ler um valor inteiro positivo ou negativo e apresentar o número como positivo.

public class Ex04B {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número inteiro:");
        int numero = sc.nextInt();

        if (numero < 0) {
            numero = numero * -1;
        }

        System.out.println("Valor em módulo: " + numero);

    }

}