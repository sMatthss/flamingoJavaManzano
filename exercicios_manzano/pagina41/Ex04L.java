package pagina41;

import java.util.Scanner;

//Exercício Ex04L - Saudação por sexo
//Ler nome e sexo de uma pessoa e apresentar "Ilmo Sr." ou "Ilma Sra." junto ao nome.

public class Ex04L {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite seu nome:");
        String nome = sc.nextLine();

        System.out.println("Digite seu sexo (M/F):");
        String sexo = sc.nextLine();

        if (sexo.equalsIgnoreCase("M") || sexo.equalsIgnoreCase("masculino")) {
            System.out.println("Ilmo Sr. " + nome);
        } else if (sexo.equalsIgnoreCase("F") || sexo.equalsIgnoreCase("feminino")) {
            System.out.println("Ilma Sra. " + nome);
        } else {
            System.out.println("Sexo inválido.");
        }

    }

}