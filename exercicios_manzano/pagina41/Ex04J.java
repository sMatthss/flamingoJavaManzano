package pagina41;

import java.util.Scanner;

//Exercício Ex04J - Faixa permitida (1 a 9)
//Ler um valor e indicar se está na faixa de 1 a 9 ou fora da faixa permitida.

public class Ex04J {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um valor inteiro:");
        int valor = sc.nextInt();

        if (valor >= 1 && valor <= 9) {
            System.out.println("O valor está na faixa permitida");
        } else {
            System.out.println("O valor está fora da faixa permitida");
        }

    }

}