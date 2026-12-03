package pagina41;

import java.util.Scanner;

//Exercício Ex4K - Operador lógico NÃO (não maior que 3)
//Ler um determinado valor inteiro e apresentá-lo caso o valor não seja maior que três.

public class Ex04K {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um valor inteiro:");
        int valor = sc.nextInt();

        if (!(valor > 3)) {
            System.out.println("Valor informado: " + valor);
        }

    }

}