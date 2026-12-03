package pagina66;

//Exercício Ex01D - Somatório dos pares de 1 a 500 (for)
//Apresentar no final o somatório dos valores pares existentes na faixa de 1 até 500.

public class Ex01D {
    static void main(String[] args) {

        int somaPares = 0;

        for (int i = 1; i <= 500; i++) {
            if (i % 2 == 0) {
                somaPares += i;
            }
        }

        System.out.println("Somatório dos pares de 1 a 500: " + somaPares);

    }

}