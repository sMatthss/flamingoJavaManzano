package pagina50;

//Exercício Ex01B - Somatório dos pares de 1 a 500 (do-while)
//Elaborar um programa que apresente no final o somatório dos valores pares de 1 até 500.

public class Ex01B {
    static void main(String[] args) {

        int contador = 1;
        int somaPares = 0;

        do {
            if (contador % 2 == 0) {
                somaPares += contador;
            }
            contador++;
        } while (contador <= 500);

        System.out.println("Somatório dos pares de 1 a 500: " + somaPares);

    }

}