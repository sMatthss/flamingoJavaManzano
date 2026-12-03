package pagina50;

//Exercício Ex01A - Quadrados de 15 a 200 (do-while)
//Apresentar os quadrados dos números inteiros de 15 a 200.

public class Ex01A {
    static void main(String[] args) {

        int numero = 15;

        do {
            System.out.println(numero + "² = " + (numero * numero));
            numero++;
        } while (numero <= 200);

    }

}