package pagina25;

import java.util.Scanner;

//Exercício Ex07C - Volume da lata de óleo
//Calcular e apresentar o valor do volume de uma lata de óleo.

public class Ex07C {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o raio da lata:");
        double raio = sc.nextDouble();

        System.out.println("Digite a altura da lata:");
        double altura = sc.nextDouble();

        double volume = Math.PI * Math.pow(raio, 2) * altura;

        System.out.println("Volume da lata de óleo: " + volume);

    }

}
