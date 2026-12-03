package pagina50;

//Exercício Ex01D - Grãos de trigo no tabuleiro de xadrez (do-while)
//Calcular o somatório de grãos dobrando a cada quadro até o 64º quadro.

public class Ex01D {
    static void main(String[] args) {

        int quadro = 1;
        double graosNoQuadro = 1;
        double totalGraos = 0;

        do {
            totalGraos += graosNoQuadro;
            graosNoQuadro *= 2;
            quadro++;
        } while (quadro <= 64);

        System.out.println("Somatório total de grãos de trigo: " + totalGraos);

    }

}