public class Main {
    public static void main(String[] args) {
        Matriz matriz = new Matriz(2, 3); // 2 linhas, 3 colunas

        matriz.inserir(5);
        matriz.inserir(3);
        matriz.inserir(8);
        matriz.inserir(3);
        matriz.inserir(1);
        matriz.inserir(9);

        System.out.println("Matriz:");
        matriz.exibir();

        System.out.println("Maior elemento: " + matriz.obterMaior());
        System.out.println("Menor elemento: " + matriz.obterMenor());
        System.out.println("Média dos elementos: " + matriz.calcularMedia());
        System.out.println("Soma total: " + matriz.calcularSoma());
        System.out.println("Ocorrências do número 3: " + matriz.contarOcorrencias(3));
    }
}