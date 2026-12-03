package pagina50;

import java.util.Scanner;

//Exercício Ex01H - Área total da residência (do-while)
//Solicitar nome, largura e comprimento de cômodos e acumular área até responder "NAO".

public class Ex01H {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double areaTotal = 0;
        String continuar;

        do {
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
        } while (continuar.equals("SIM"));

        System.out.println("Área total acumulada da residência: " + areaTotal + " m²");

    }

}