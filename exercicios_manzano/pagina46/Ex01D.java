package pagina46;

//Exercício Ex01D - Ímpares de 0 a 20 (while)
//Apresentar todos os valores numéricos inteiros ímpares situados na faixa de 0 a 20.

public class Ex01D {
    static void main(String[] args) {

        int contador = 0;

        while (contador <= 20) {
            if (contador % 2 != 0) {
                System.out.println(contador);
            }
            contador++;
        }

    }

}