package pagina66;

//Exercício Ex01K - Fatorial dos ímpares de 1 a 10 (for)
//Apresentar como resultado o valor do fatorial dos valores ímpares na faixa de 1 a 10.

public class Ex01K {
    static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            if (i % 2 != 0) {
                int fatorial = 1;
                for (int j = 1; j <= i; j++) {
                    fatorial *= j;
                }
                System.out.println("Fatorial de " + i + " = " + fatorial);
            }
        }

    }

}