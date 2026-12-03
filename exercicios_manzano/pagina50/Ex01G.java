package pagina50;

//Exercício Ex01G - Fatorial dos ímpares de 1 a 10 (do-while)
//Apresentar o valor do fatorial dos valores ímpares situados na faixa de 1 a 10.

public class Ex01G {
    static void main(String[] args) {

        int numero = 1;

        do {
            if (numero % 2 != 0) {
                int fatorial = 1;
                int i = 1;
                do {
                    fatorial *= i;
                    i++;
                } while (i <= numero);

                System.out.println("Fatorial de " + numero + " = " + fatorial);
            }
            numero++;
        } while (numero <= 10);

    }

}