package pagina25;

import java.util.Scanner;

//Exercício Ex07H - Volume de caixa retangular
//Calcule e apresente o volume de uma caixa retangular (COMPRIMENTO * LARGURA * ALTURA).

public class Ex07H {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o comprimento:");
        double comprimento = sc.nextDouble();

        System.out.println("Digite a largura:");
        double largura = sc.nextDouble();

        System.out.println("Digite a altura:");
        double altura = sc.nextDouble();

        double volume = comprimento * largura * altura;

        System.out.println("Volume da caixa retangular: " + volume);

    }

}