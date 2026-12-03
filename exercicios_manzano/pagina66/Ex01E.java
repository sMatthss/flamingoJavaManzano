package pagina66;

//Exercício Ex01E - Ímpares de 0 a 20 (for)
//Apresentar todos os valores numéricos inteiros ímpares situados na faixa de 0 a 20.

public class Ex01E {
    static void main(String[] args) {

        for (int i = 0; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }

    }

}