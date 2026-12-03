package pagina41;

import java.util.Scanner;

//Exercício Ex04F - Ordem crescente
//Efetuar a leitura de três valores (A, B e C) e apresentá-los dispostos em ordem crescente.

public class Ex04F {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor de A:");
        double valorA = sc.nextDouble();
        System.out.println("Digite o valor de B:");
        double valorB = sc.nextDouble();
        System.out.println("Digite o valor de C:");
        double valorC = sc.nextDouble();

        double aux;
        if (valorA > valorB) {
            aux = valorA;
            valorA = valorB;
            valorB = aux;
        }
        if (valorA > valorC) {
            aux = valorA;
            valorA = valorC;
            valorC = aux;
        }
        if (valorB > valorC) {
            aux = valorB;
            valorB = valorC;
            valorC = aux;
        }

        System.out.println("Ordem crescente: " + valorA + ", " + valorB + ", " + valorC);

    }

}