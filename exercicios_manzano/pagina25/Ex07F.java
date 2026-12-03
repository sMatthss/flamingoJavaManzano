package pagina25;

import java.util.Scanner;

//Exercício Ex07F - Troca de valores
//Ler dois valores para A e B, efetuar a troca entre eles e apresentar os valores trocados.

public class Ex07F {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor de A:");
        String valorA = sc.nextLine();

        System.out.println("Digite o valor de B:");
        String valorB = sc.nextLine();

        String aux = valorA;
        valorA = valorB;
        valorB = aux;

        System.out.println("Novo valor de A: " + valorA);
        System.out.println("Novo valor de B: " + valorB);

    }

}