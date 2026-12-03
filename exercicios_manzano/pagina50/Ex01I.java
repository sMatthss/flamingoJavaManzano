package pagina50;

import java.util.Scanner;

//Exercício Ex01I - Maior e menor até negativo (do-while)
//Ler valores positivos inteiros até que um negativo seja informado e apresentar maior e menor.

public class Ex01I {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int valor;
        int maior = 0;
        int menor = 0;
        boolean primeiro = true;

        do {
            System.out.println("Digite um valor positivo inteiro (negativo para sair):");
            valor = sc.nextInt();

            if (valor >= 0) {
                if (primeiro) {
                    maior = valor;
                    menor = valor;
                    primeiro = false;
                } else {
                    if (valor > maior) maior = valor;
                    if (valor < menor) menor = valor;
                }
            }
        } while (valor >= 0);

        if (!primeiro) {
            System.out.println("Maior valor informado: " + maior);
            System.out.println("Menor valor informado: " + menor);
        } else {
            System.out.println("Nenhum valor positivo foi informado.");
        }

    }

}