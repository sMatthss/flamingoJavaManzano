package pagina46;

//Exercício Ex01J - Soma e média dos pares de 50 a 70 (while)
//Apresentar os resultados da soma e da média aritmética dos pares situados de 50 a 70.

public class Ex01J {
    static void main(String[] args) {

        int contador = 50;
        int soma = 0;
        int qtdPares = 0;

        while (contador <= 70) {
            if (contador % 2 == 0) {
                soma += contador;
                qtdPares++;
            }
            contador++;
        }

        double media = (double) soma / qtdPares;

        System.out.println("Soma dos pares (50 a 70): " + soma);
        System.out.println("Média aritmética: " + media);

    }

}