package pagina46;

//Exercício Ex01C - Somatório dos pares de 1 a 500 (while)
//Elaborar um programa que apresente no final o somatório dos valores pares de 1 até 500.

public class Ex01C {
    static void main(String[] args) {

        int contador = 1;
        int somaPares = 0;

        while (contador <= 500) {
            if (contador % 2 == 0) {
                somaPares += contador;
            }
            contador++;
        }

        System.out.println("Somatório dos pares de 1 até 500: " + somaPares);

    }

}