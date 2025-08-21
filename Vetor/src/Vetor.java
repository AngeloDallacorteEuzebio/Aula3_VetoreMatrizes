public class Vetor {
    private String[] elementos;
    private int tamanho;

    // Construtor
    public Vetor(int capacidade) {
        elementos = new String[capacidade];
        tamanho = 0;
    }

    // Adicionar elemento ao final
    public void adicionar(String elemento) {
        if (tamanho == elementos.length) {
            aumentarCapacidade();
        }
        elementos[tamanho++] = elemento;
    }

    // Adicionar elemento em uma posição específica
    public void adicionar(int posicao, String elemento) {
        if (posicao < 0 || posicao > tamanho) {
            throw new IllegalArgumentException("Posição inválida");
        }
        if (tamanho == elementos.length) {
            aumentarCapacidade();
        }
        for (int i = tamanho - 1; i >= posicao; i--) {
            elementos[i + 1] = elementos[i];
        }
        elementos[posicao] = elemento;
        tamanho++;
    }

    // Obter elemento de uma posição
    public String obter(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            throw new IllegalArgumentException("Posição inválida");
        }
        return elementos[posicao];
    }

    // Alterar elemento de uma posição
    public void alterar(int posicao, String novoValor) {
        if (posicao < 0 || posicao >= tamanho) {
            throw new IllegalArgumentException("Posição inválida");
        }
        elementos[posicao] = novoValor;
    }

    // Aumentar a capacidade
    private void aumentarCapacidade() {
        String[] novoArray = new String[elementos.length * 2];
        for (int i = 0; i < elementos.length; i++) {
            novoArray[i] = elementos[i];
        }
        elementos = novoArray;
    }

    // Remover elemento pelo índice
    public void removerPorIndice(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            throw new IllegalArgumentException("Posição inválida");
        }
        for (int i = posicao; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }
        elementos[--tamanho] = null;
    }

    // Remover elemento pelo valor
    public boolean removerPorValor(String valor) {
        int posicao = -1;
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i].equals(valor)) {
                posicao = i;
                break;
            }
        }
        if (posicao != -1) {
            removerPorIndice(posicao);
            return true;
        }
        return false;
    }

    // Verificar se um elemento existe
    public boolean contem(String valor) {
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i].equals(valor)) {
                return true;
            }
        }
        return false;
    }

    // Obter tamanho atual do vetor
    public int tamanho() {
        return tamanho;
    }

    // Verificar se o vetor está vazio
    public boolean estaVazio() {
        return tamanho == 0;
    }

    // Limpar o vetor
    public void limpar() {
        for (int i = 0; i < tamanho; i++) {
            elementos[i] = null;
        }
        tamanho = 0;
    }

    // Listar elementos
    @Override
    public String toString() {
        if (tamanho == 0) return "[]";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < tamanho - 1; i++) {
            sb.append(elementos[i]).append(", ");
        }
        sb.append(elementos[tamanho - 1]).append("]");
        return sb.toString();
    }
}
