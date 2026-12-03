package pagina46;

import java.util.Scanner;

//Exercício Ex01L - Maior e menor até digitar negativo (while)
//Ler valores positivos inteiros até que um negativo seja informado; exibir maior e menor.

public class Ex01L {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um valor positivo inteiro (ou negativo para sair):");
        int valor = sc.nextInt();

        if (valor >= 0) {
            int maior = valor;
            int menor = valor;

            while (valor >= 0) {
                if (valor > maior) {
                    maior = valor;
                }
                if (valor < menor) {
                    menor = valor;
                }
                System.out.println("Digite outro valor positivo inteiro (ou negativo para sair):");
                valor = sc.nextInt();
            }

            System.out.println("Maior valor informado: " + maior);
            System.out.println("Menor valor informado: " + menor);
        } else {
            System.out.println("Nenhum valor positivo foi informado.");
        }

    }

}