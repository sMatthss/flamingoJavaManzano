package pagina41;

import java.util.Scanner;

//Exercício Ex04C - Média escolar simples
//Ler quatro notas, calcular média e informar aprovação (média >= 5) ou reprovação.

public class Ex04C {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a nota 1:");
        double nota1 = sc.nextDouble();
        System.out.println("Digite a nota 2:");
        double nota2 = sc.nextDouble();
        System.out.println("Digite a nota 3:");
        double nota3 = sc.nextDouble();
        System.out.println("Digite a nota 4:");
        double nota4 = sc.nextDouble();

        double media = (nota1 + nota2 + nota3 + nota4) / 4;

        if (media >= 5) {
            System.out.println("Aluno aprovado! Média: " + media);
        } else {
            System.out.println("Aluno reprovado. Média: " + media);
        }

    }

}