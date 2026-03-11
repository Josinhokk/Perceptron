public class Perceptron {
    static void main() {
        //taxa de aprendizado
        double n = 0.6;
        int numEntradas = 3;
        double[][] matriz = {
                {-1, 0, 0, 0},
                {-1, 1, 0, 1},
                {-1, 0, 1, 1},
                {-1, 1, 1, 1}
        };
        double pesos[];
        double target;
        pesos = new double[numEntradas];
        for (int i = 0; i < numEntradas; i++) {
            pesos[i] = (Math.random() * 2) - 1;
        }
        //Soma ponderada x0.w0+x1.w1+x2.w2
        int epocas = 0;
        int flag = 1;
        while (flag == 1) {
            flag = 0;
            epocas++;

            //percorre as linhas
            for (int i = 0; i < matriz.length; i++) {
                double soma = 0;


                for (int j = 0; j < numEntradas; j++) {
                    soma += matriz[i][j] * pesos[j];
                }

                int y;
                //Função de ativação 0 ou 1

                if (soma >= 0) {
                    y = 1;
                } else {
                    y = 0;
                }

                //Verificar erro
                target = matriz[i][3];
                double erro = target - y;
                if (erro != 0) {
                    flag = 1;
                    //Atualizar os pesos
                    for (int j = 0; j < numEntradas; j++) {
                        pesos[j] = pesos[j] + n * erro * matriz[i][j];
                    }
                    System.out.print("Época: " + epocas + " | Erro na linha: " + i + " | Novos pesos: ");
                    for (int p = 0; p < numEntradas; p++) {
                        // Usamos printf para formatar com 2 casas decimais e ficar bonito de ler
                        System.out.printf("[%.2f] ", pesos[p]);
                    }
                    System.out.println();
                }


            }

        }


    }
}
