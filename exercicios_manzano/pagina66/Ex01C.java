package pagina66;

//Exercício Ex01C - Soma dos 100 primeiros inteiros (for)
//Apresentar o total da soma obtida dos cem primeiros números inteiros (1+2+3+...+100).

public class Ex01C {
    static void main(String[] args) {

        int soma = 0;

        for (int i = 1; i <= 100; i++) {
            soma += i;
        }

        System.out.println("Soma dos 100 primeiros números inteiros: " + soma);

    }

}