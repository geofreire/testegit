public class Banco {

    static final int TAMANHO = 100;

    static int[] contas = new int[TAMANHO];

    static int quantidade = 5; 

    public static void main(String[] args) {
        for (int i = 0; i < quantidade; i++) {
            contas[i] = i + 1; 
        }

        System.out.println("Vetor original:");
        mostrarVetor();

        inserirNaPosicao(2, 99);
        System.out.println("\nApós inserir 99 na posição 2:");
        mostrarVetor();

        removerNaPosicao(3);
        System.out.println("\nApós remover posição 3:");
        mostrarVetor();
    }

    //valor em uma posição específica
    public static void inserirNaPosicao(int posicao, int valor) {
        if (quantidade >= TAMANHO) {
            System.out.println("Não há espaço disponível no vetor.");
            return;
        }
        if (posicao < 0 || posicao > quantidade) {
            System.out.println("Posição inválida para inserção.");
            return;
        }

        //elementos para a direita
        for (int i = quantidade; i > posicao; i--) {
            contas[i] = contas[i - 1];
        }

        contas[posicao] = valor;
        quantidade++;
    }

    //remover valor de uma posição específica
    public static void removerNaPosicao(int posicao) {
        if (!posicaoOcupada(posicao)) {
            System.out.println("Posição inválida ou não ocupada.");
            return;
        }

        //elementos para a esquerda
        for (int i = posicao; i < quantidade - 1; i++) {
            contas[i] = contas[i + 1];
        }

        // Opcional: limpar a última posição agora vazia
        contas[quantidade - 1] = 0;

        quantidade--;
    }

    //posição ocupada
    public static boolean posicaoOcupada(int posicao) {
        return posicao >= 0 && posicao < quantidade;
    }

    //quantidade atual
    public static void mostrarVetor() {
        for (int i = 0; i < quantidade; i++) {
            System.out.print(contas[i] + " ");
        }
        System.out.println();
    }
}

