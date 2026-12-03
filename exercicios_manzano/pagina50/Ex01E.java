package pagina50;

import java.util.Scanner;

//Exercício Ex01E - Somatório do fatorial de 15 valores (do-while)
//Ler 15 valores inteiros e apresentar no final o somatório da fatorial de cada valor lido.

public class Ex01E {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 1;
        long somaFatoriais = 0;

        do {
            System.out.println("Digite o " + contador + "º número inteiro:");
            int valor = sc.nextInt();

            long fatorial = 1;
            int i = 1;
            if (valor > 0) {
                do {
                    fatorial *= i;
                    i++;
                } while (i <= valor);
            }

            somaFatoriais += fatorial;
            contador++;
        } while (contador <= 15);

        System.out.println("Somatório dos fatoriais: " + somaFatoriais);

    }

}