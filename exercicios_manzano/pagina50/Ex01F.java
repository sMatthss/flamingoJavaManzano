package pagina50;

import java.util.Scanner;

//Exercício Ex01F - Somatório, média e total de positivos lidos (do-while)
//Ler valores numéricos enquanto positivos; parar no negativo evitando divisão por zero.

public class Ex01F {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double soma = 0;
        int totalLidos = 0;
        double valor;

        do {
            System.out.println("Digite um valor numérico (negativo para encerrar):");
            valor = sc.nextDouble();

            if (valor >= 0) {
                soma += valor;
                totalLidos++;
            }
        } while (valor >= 0);

        if (totalLidos > 0) {
            double media = soma / totalLidos;
            System.out.println("Total de valores lidos: " + totalLidos);
            System.out.println("Somatório: " + soma);
            System.out.println("Média aritmética: " + media);
        } else {
            System.out.println("Nenhum valor positivo foi informado.");
        }

    }

}