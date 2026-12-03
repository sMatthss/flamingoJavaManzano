package pagina66;

//Exercício Ex01F - Divisíveis por 4 menores que 200 (for)
//Apresentar todos os números divisíveis por 4 que sejam menores que 200 iniciando em 1.

public class Ex01F {
    static void main(String[] args) {

        for (int i = 1; i < 200; i++) {
            if (i % 4 == 0) {
                System.out.println(i);
            }
        }

    }

}