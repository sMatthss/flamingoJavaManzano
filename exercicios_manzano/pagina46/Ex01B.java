package pagina46;

//Exercício Ex01B - Soma dos 100 primeiros inteiros (while)
//Apresentar o total da soma obtida dos cem primeiros números inteiros (1+2+3+...+100).

public class Ex01B {
    static void main(String[] args) {

        int contador = 1;
        int soma = 0;

        while (contador <= 100) {
            soma += contador;
            contador++;
        }

        System.out.println("Soma dos 100 primeiros números inteiros: " + soma);

    }

}