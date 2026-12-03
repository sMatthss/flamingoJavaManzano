package pagina46;

//Exercício Ex01E - Potências de 3 (expoente 0 a 15 com while)
//Apresentar os resultados das potências de 3, variando do expoente 0 até o 15, sem usar Math.pow.

public class Ex01E {
    static void main(String[] args) {

        int expoente = 0;
        int potencia = 1;

        while (expoente <= 15) {
            if (expoente == 0) {
                potencia = 1;
            } else {
                potencia = potencia * 3;
            }
            System.out.println("3 ^ " + expoente + " = " + potencia);
            expoente++;
        }

    }

}