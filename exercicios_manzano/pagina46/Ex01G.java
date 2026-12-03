package pagina46;

//Exercício Ex01G - Série de Fibonacci até o 15º termo (while)
//Escreva um programa que apresente a série de Fibonacci até o décimo quinto termo.

public class Ex01G {
    static void main(String[] args) {

        int anterior = 1;
        int atual = 1;
        int contador = 3;

        System.out.println("Termo 1: " + anterior);
        System.out.println("Termo 2: " + atual);

        while (contador <= 15) {
            int proximo = anterior + atual;
            System.out.println("Termo " + contador + ": " + proximo);
            anterior = atual;
            atual = proximo;
            contador++;
        }

    }

}