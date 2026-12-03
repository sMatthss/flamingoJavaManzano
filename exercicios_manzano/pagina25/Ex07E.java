package pagina25;

import java.util.Scanner;

//Exercício Ex07E - Prestação em atraso
//Efetuar o cálculo e a apresentação do valor de uma prestação em atraso.

public class Ex07E {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor original da prestação:");
        double valor = sc.nextDouble();

        System.out.println("Digite a taxa de juros (%):");
        double taxa = sc.nextDouble();

        System.out.println("Digite o tempo de atraso:");
        double tempo = sc.nextDouble();

        double prestacao = valor + (valor * (taxa / 100) * tempo);

        System.out.println("Valor da prestação em atraso: R$ " + prestacao);

    }

}