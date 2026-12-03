package pagina41;

import java.util.Scanner;

//Exercício Ex04D - Média escolar com exame
//Ler quatro notas. Se média >= 7 aprovado; senão pedir nota de exame e verificar nova média >= 5.

public class Ex04D {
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

        if (media >= 7) {
            System.out.println("Aluno aprovado! Média: " + media);
        } else {
            System.out.println("Digite a nota do exame:");
            double exame = sc.nextDouble();
            double novaMedia = (media + exame) / 2;

            if (novaMedia >= 5) {
                System.out.println("Aluno aprovado em exame! Nova média: " + novaMedia);
            } else {
                System.out.println("Aluno reprovado. Nova média: " + novaMedia);
            }
        }

    }

}