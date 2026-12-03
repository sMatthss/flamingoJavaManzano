package pagina25;

import java.util.Scanner;

//Exercício Ex07K - Conversão Real para Dólar
//Apresentar o valor da conversão em dólar de um valor lido em real.

public class Ex07K {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a cotação atual do dólar:");
        double cotacao = sc.nextDouble();

        System.out.println("Digite a quantidade de reais disponíveis:");
        double reais = sc.nextDouble();

        double dolares = reais / cotacao;

        System.out.println("Valor em dólares: US$ " + dolares);

    }

}