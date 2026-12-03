package pagina25;

import java.util.Scanner;

//Exercício Ex07J - Conversão Dólar para Real
//Apresentar o valor da conversão em real de um valor lido em dólar.

public class Ex07J {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a cotação atual do dólar:");
        double cotacao = sc.nextDouble();

        System.out.println("Digite a quantidade de dólares disponíveis:");
        double dolares = sc.nextDouble();

        double reais = dolares * cotacao;

        System.out.println("Valor em reais: R$ " + reais);

    }

}