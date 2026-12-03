package pagina41;

import java.util.Scanner;

//Exercício Ex04E - Equação de segundo grau
//Ler A, B e C e calcular as raízes da equação de 2º grau (Bhaskara) se A != 0.

public class Ex04E {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor de A:");
        double valorA = sc.nextDouble();

        if (valorA == 0) {
            System.out.println("Não é uma equação de segundo grau (A deve ser diferente de zero).");
        } else {
            System.out.println("Digite o valor de B:");
            double valorB = sc.nextDouble();
            System.out.println("Digite o valor de C:");
            double valorC = sc.nextDouble();

            double delta = (valorB * valorB) - (4 * valorA * valorC);

            if (delta < 0) {
                System.out.println("Não existem raízes reais.");
            } else {
                double raizX1 = (-valorB + Math.sqrt(delta)) / (2 * valorA);
                double raizX2 = (-valorB - Math.sqrt(delta)) / (2 * valorA);
                System.out.println("Raiz X1: " + raizX1);
                System.out.println("Raiz X2: " + raizX2);
            }
        }

    }

}