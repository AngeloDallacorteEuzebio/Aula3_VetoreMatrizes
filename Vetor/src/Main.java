public class Main {
            public static void main(String[] args) {
                Vetor vetor = new Vetor(3);

                vetor.adicionar("Lucas");
                vetor.adicionar("Mariana");
                vetor.adicionar("João");
                vetor.adicionar("Beatriz");

                vetor.adicionar(2, "Rafael");

                vetor.alterar(0, "Ana");

                System.out.println("Elemento na posição 2: " + vetor.obter(2));

                System.out.println("Contém 'João'? " + vetor.contem("João"));

                vetor.removerPorIndice(1);

                vetor.removerPorValor("Beatriz");

                System.out.println("Tamanho atual: " + vetor.tamanho());

                System.out.println("Está vazio? " + vetor.estaVazio());

                System.out.println("Elementos: " + vetor);

                vetor.limpar();
                System.out.println("Após limpar: " + vetor);
            }
        }