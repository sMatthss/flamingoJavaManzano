package pagina66;

import java.util.Scanner;

//Exercício Ex01B - Tabuada com for
//Apresentar os resultados de uma tabuada de multiplicar (de 1 até 10) de um número qualquer.

public class Ex01B {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número para ver a tabuada:");
        int numero = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

    }

}