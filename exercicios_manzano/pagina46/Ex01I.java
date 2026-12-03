package pagina46;

import java.util.Scanner;

//Exercício Ex01I - Somatório e média de 10 valores (while)
//Efetuar a leitura de 10 valores numéricos e apresentar no final o somatório e a média.

public class Ex01I {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 1;
        double soma = 0;

        while (contador <= 10) {
            System.out.println("Digite o " + contador + "º valor:");
            double valor = sc.nextDouble();
            soma += valor;
            contador++;
        }

        double media = soma / 10;

        System.out.println("Somatório total: " + soma);
        System.out.println("Média aritmética: " + media);

    }

}