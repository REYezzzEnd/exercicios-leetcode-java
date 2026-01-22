import java.util.*;

class Solution3507 {

    public static int minimumPairRemoval(int[] nums) {

        List<Integer> numsList = new ArrayList<>();
        int contador = 0;

        for (int num : nums) {
            numsList.add(num);
        }

        boolean naoDecrescente = false;

        while (!naoDecrescente) {

            naoDecrescente = true;
            for (int i = 1; i < numsList.size(); i++) {
                if (numsList.get(i) < numsList.get(i - 1)) {
                    naoDecrescente = false;
                    break;
                }
            }

            if (naoDecrescente)
                break;

            int menorSoma = numsList.get(0) + numsList.get(1);
            int indiceMenorPar = 0;

            for (int i = 1; i < numsList.size() - 1; i++) {
                int somaAtual = numsList.get(i) + numsList.get(i + 1);
                if (somaAtual < menorSoma) {
                    menorSoma = somaAtual;
                    indiceMenorPar = i;
                }
            }

            numsList.set(indiceMenorPar, menorSoma);
            numsList.remove(indiceMenorPar + 1);

            contador++;
        }

        return contador;
    }
}
