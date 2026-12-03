package pagina41;

import java.util.Scanner;

//Exercício Ex04G - Divisíveis por 2 e 3
//Ler quatro números inteiros e apresentar os números que são divisíveis por 2 e 3.

public class Ex04G {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o 1º número:");
        int numero1 = sc.nextInt();
        System.out.println("Digite o 2º número:");
        int numero2 = sc.nextInt();
        System.out.println("Digite o 3º número:");
        int numero3 = sc.nextInt();
        System.out.println("Digite o 4º número:");
        int numero4 = sc.nextInt();

        System.out.println("Divisíveis por 2 e 3:");
        if (numero1 % 2 == 0 && numero1 % 3 == 0) {
            System.out.println(numero1);
        }
        if (numero2 % 2 == 0 && numero2 % 3 == 0) {
            System.out.println(numero2);
        }
        if (numero3 % 2 == 0 && numero3 % 3 == 0) {
            System.out.println(numero3);
        }
        if (numero4 % 2 == 0 && numero4 % 3 == 0) {
            System.out.println(numero4);
        }

    }

}