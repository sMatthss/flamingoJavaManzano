package pagina25;

import java.util.Scanner;

//Exercício Ex07G - Propriedade distributiva
//Ler quatro números inteiros e apresentar os 12 resultados de adição e multiplicação combinados.

public class Ex07G {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor de A:");
        int valorA = sc.nextInt();
        System.out.println("Digite o valor de B:");
        int valorB = sc.nextInt();
        System.out.println("Digite o valor de C:");
        int valorC = sc.nextInt();
        System.out.println("Digite o valor de D:");
        int valorD = sc.nextInt();

        System.out.println("Somas:");
        System.out.println("A + B = " + (valorA + valorB));
        System.out.println("A + C = " + (valorA + valorC));
        System.out.println("A + D = " + (valorA + valorD));
        System.out.println("B + C = " + (valorB + valorC));
        System.out.println("B + D = " + (valorB + valorD));
        System.out.println("C + D = " + (valorC + valorD));

        System.out.println("Multiplicações:");
        System.out.println("A * B = " + (valorA * valorB));
        System.out.println("A * C = " + (valorA * valorC));
        System.out.println("A * D = " + (valorA * valorD));
        System.out.println("B * C = " + (valorB * valorC));
        System.out.println("B * D = " + (valorB * valorD));
        System.out.println("C * D = " + (valorC * valorD));

    }

}