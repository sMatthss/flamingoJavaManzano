package pagina66;

//Exercício Ex01G - Potências de 3 (expoente 0 a 15 com for)
//Apresentar os resultados das potências de 3, do expoente 0 até 15, sem operador de potência.

public class Ex01G {
    static void main(String[] args) {

        int potencia = 1;

        for (int expoente = 0; expoente <= 15; expoente++) {
            if (expoente == 0) {
                potencia = 1;
            } else {
                potencia = potencia * 3;
            }
            System.out.println("3 ^ " + expoente + " = " + potencia);
        }

    }

}