package pagina41;

import java.util.Scanner;

//Exercício Ex04H - Maior e menor de 5 números
//Efetuar a leitura de cinco números inteiros e identificar o maior e o menor valores.

public class Ex04H {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o 1º número:");
        int numero1 = sc.nextInt();
        int maior = numero1;
        int menor = numero1;

        System.out.println("Digite o 2º número:");
        int numero2 = sc.nextInt();
        if (numero2 > maior) maior = numero2;
        if (numero2 < menor) menor = numero2;

        System.out.println("Digite o 3º número:");
        int numero3 = sc.nextInt();
        if (numero3 > maior) maior = numero3;
        if (numero3 < menor) menor = numero3;

        System.out.println("Digite o 4º número:");
        int numero4 = sc.nextInt();
        if (numero4 > maior) maior = numero4;
        if (numero4 < menor) menor = numero4;

        System.out.println("Digite o 5º número:");
        int numero5 = sc.nextInt();
        if (numero5 > maior) maior = numero5;
        if (numero5 < menor) menor = numero5;

        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);

    }

}