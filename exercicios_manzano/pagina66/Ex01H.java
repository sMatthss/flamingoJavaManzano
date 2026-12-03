package pagina66;

import java.util.Scanner;

//Exercício Ex01H - Potência de base e expoente quaisquer (for)
//Calcular B^E sem utilizar operador/função de exponenciação.

public class Ex01H {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor da base:");
        int base = sc.nextInt();

        System.out.println("Digite o valor do expoente:");
        int expoente = sc.nextInt();

        int resultado = 1;

        for (int i = 1; i <= expoente; i++) {
            resultado = resultado * base;
        }

        System.out.println(base + " elevado a " + expoente + " = " + resultado);

    }

}