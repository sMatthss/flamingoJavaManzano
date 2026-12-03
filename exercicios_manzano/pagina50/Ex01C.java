package pagina50;

//Exercício Ex01C - Divisíveis por 4 menores que 200 (do-while)
//Apresentar todos os números divisíveis por 4 que sejam menores que 200 iniciando contador em 1.

public class Ex01C {
    static void main(String[] args) {

        int contador = 1;

        do {
            if (contador % 4 == 0) {
                System.out.println(contador);
            }
            contador++;
        } while (contador < 200);

    }

}