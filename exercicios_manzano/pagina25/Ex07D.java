package pagina25;

import java.util.Scanner;

//Exercício Ex07D - Consumo de combustível em viagem
//Calcular distância percorrida e litros usados (12 Km/L) a partir do tempo e velocidade média.

public class Ex07D {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o tempo gasto na viagem (em horas):");
        double tempo = sc.nextDouble();

        System.out.println("Digite a velocidade média (em Km/h):");
        double velocidade = sc.nextDouble();

        double distancia = tempo * velocidade;
        double litrosUsados = distancia / 12.0;

        System.out.println("Velocidade média: " + velocidade + " Km/h");
        System.out.println("Tempo gasto: " + tempo + " h");
        System.out.println("Distância percorrida: " + distancia + " Km");
        System.out.println("Litros utilizados: " + litrosUsados + " L");

    }

}
