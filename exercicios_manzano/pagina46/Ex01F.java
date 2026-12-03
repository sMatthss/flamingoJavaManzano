package pagina46;

import java.util.Scanner;

//Exercício Ex01F - Potência de base e expoente quaisquer (while)
//Calcular B^E sem utilizar operador/função de exponenciação.

public class Ex01F {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor da base:");
        int base = sc.nextInt();

        System.out.println("Digite o valor do expoente:");
        int expoente = sc.nextInt();

        int resultado = 1;
        int contador = 1;

        while (contador <= expoente) {
            resultado = resultado * base;
            contador++;
        }

        System.out.println(base + " elevado a " + expoente + " = " + resultado);

    }

}