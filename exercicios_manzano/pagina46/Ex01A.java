package pagina46;

import java.util.Scanner;

//Exercício E01A - Tabuada com while
//Apresentar os resultados de uma tabuada de multiplicar (de 1 até 10) de um número qualquer.

public class Ex01A {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número para ver a tabuada:");
        int numero = sc.nextInt();

        int contador = 1;
        while (contador <= 10) {
            System.out.println(numero + " x " + contador + " = " + (numero * contador));
            contador++;
        }

    }

}