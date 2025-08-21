public class Matriz {
    private int[][] elementos;
    private int linhas;
    private int colunas;
    private int linhaAtual = 0;
    private int colunaAtual = 0;

    // Construtor
    public Matriz(int linhas, int colunas) {
        this.linhas = linhas;
        this.colunas = colunas;
        elementos = new int[linhas][colunas];
    }

    // Inserir elementos no final (preenchimento sequencial)
    public void inserir(int valor) {
        if (linhaAtual >= linhas) {
            throw new RuntimeException("Matriz cheia. Não é possível inserir mais elementos.");
        }
        elementos[linhaAtual][colunaAtual] = valor;
        colunaAtual++;
        if (colunaAtual == colunas) {
            colunaAtual = 0;
            linhaAtual++;
        }
    }

    // Obter maior elemento
    public int obterMaior() {
        int maior = elementos[0][0];
        for (int[] linha : elementos) {
            for (int valor : linha) {
                if (valor > maior) {
                    maior = valor;
                }
            }
        }
        return maior;
    }

    // Obter menor elemento
    public int obterMenor() {
        int menor = elementos[0][0];
        for (int[] linha : elementos) {
            for (int valor : linha) {
                if (valor < menor) {
                    menor = valor;
                }
            }
        }
        return menor;
    }

    // Calcular média dos elementos
    public double calcularMedia() {
        int soma = 0;
        int total = linhas * colunas;
        for (int[] linha : elementos) {
            for (int valor : linha) {
                soma += valor;
            }
        }
        return (double) soma / total;
    }

    // Calcular soma total
    public int calcularSoma() {
        int soma = 0;
        for (int[] linha : elementos) {
            for (int valor : linha) {
                soma += valor;
            }
        }
        return soma;
    }

    // Contar ocorrências de um valor
    public int contarOcorrencias(int valorBuscado) {
        int contador = 0;
        for (int[] linha : elementos) {
            for (int valor : linha) {
                if (valor == valorBuscado) {
                    contador++;
                }
            }
        }
        return contador;
    }

    // Exibir matriz
    public void exibir() {
        for (int[] linha : elementos) {
            for (int valor : linha) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }
}