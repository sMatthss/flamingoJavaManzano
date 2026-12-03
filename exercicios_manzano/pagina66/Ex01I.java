package pagina66;

//Exercício Ex01I - Série de Fibonacci até o 15º termo (for)
//Apresentar a série de Fibonacci até o décimo quinto termo.

public class Ex01I {
    static void main(String[] args) {

        int anterior = 1;
        int atual = 1;

        System.out.println("Termo 1: " + anterior);
        System.out.println("Termo 2: " + atual);

        for (int i = 3; i <= 15; i++) {
            int proximo = anterior + atual;
            System.out.println("Termo " + i + ": " + proximo);
            anterior = atual;
            atual = proximo;
        }

    }

}