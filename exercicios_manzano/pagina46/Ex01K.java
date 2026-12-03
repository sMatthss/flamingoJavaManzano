package pagina46;

import java.util.Scanner;

//Exercício Ex01K - Área total de uma residência (while)
//Ler nome, largura e comprimento dos cômodos até o usuário responder "NAO" e exibir área total.

public class Ex01K {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String continuar = "SIM";
        double areaTotal = 0;

        while (!continuar.equalsIgnoreCase("NAO")) {
            System.out.println("Digite o nome do cômodo:");
            String comodo = sc.nextLine();

            System.out.println("Digite a largura (m):");
            double largura = sc.nextDouble();

            System.out.println("Digite o comprimento (m):");
            double comprimento = sc.nextDouble();
            sc.nextLine();

            double areaComodo = largura * comprimento;
            areaTotal += areaComodo;

            System.out.println("Área do(a) " + comodo + ": " + areaComodo + " m²");
            System.out.println("Deseja continuar calculando novos cômodos? (SIM/NAO):");
            continuar = sc.nextLine();
        }

        System.out.println("Área total acumulada da residência: " + areaTotal + " m²");

    }

}