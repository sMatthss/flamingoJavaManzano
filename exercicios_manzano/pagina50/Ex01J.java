package pagina50;

import java.util.Scanner;

//Exercício Ex01J - Divisão inteira sem operador DIV (do-while)
//Apresentar o quociente inteiro da divisão contando quantas vezes o divisor cabe no dividendo.

public class Ex01J {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o dividendo:");
        int dividendo = sc.nextInt();

        System.out.println("Digite o divisor:");
        int divisor = sc.nextInt();

        int quociente = 0;
        int resto = dividendo;

        if (divisor > 0) {
            if (resto >= divisor) {
                do {
                    resto -= divisor;
                    quociente++;
                } while (resto >= divisor);
            }
            System.out.println("Resultado inteiro da divisão (quociente): " + quociente);
        } else {
            System.out.println("Divisor deve ser maior que zero.");
        }

    }

}