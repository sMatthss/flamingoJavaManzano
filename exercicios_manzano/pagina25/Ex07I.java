package pagina25;

import java.util.Scanner;

//Exercício Ex07I - Quadrado da diferença
//Ler dois inteiros (A e B) e imprimir o resultado do quadrado da diferença do primeiro pelo segundo.

public class Ex07I {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor inteiro A:");
        int valorA = sc.nextInt();

        System.out.println("Digite o valor inteiro B:");
        int valorB = sc.nextInt();

        int diferenca = valorA - valorB;
        int resultadoQuadrado = diferenca * diferenca;

        System.out.println("Quadrado da diferença: " + resultadoQuadrado);

    }

}