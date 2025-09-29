public class App {
    public static void main(String[] args) {
        // Exemplo de uso do modelo de Ordenação Polimórfica (Strategy):
        // - Os dados (Lista<Produto>) são independentes do algoritmo de ordenação.
        // - O algoritmo é injetado via interface Ordenador com um Comparator.
        // - O catálogo pré-ordena e usa busca binária eficiente.
        java.util.List<Produto> produtos = new java.util.ArrayList<>();
        produtos.add(new Produto(2, "Lápis Preto", 1.5, 0.4));
        produtos.add(new Produto(1, "Caneta Azul", 2.0, 0.5));
        produtos.add(new Produto(3, "Caderno 10 matérias", 20.0, 0.3));

        Ordenador<Produto> ordenador = new OrdenadorMergeSort<>();
        Catalogo catalogo = new Catalogo(produtos, ordenador);

        System.out.println("Busca por id=1: " + catalogo.buscarPorId(1));
        System.out.println("Produtos com prefixo 'Ca': " + catalogo.buscarPorDescricaoPrefixo("Ca"));

        // Demonstração: trocando a estratégia de ordenação para fins didáticos
        java.util.Comparator<Produto> porDescricao = java.util.Comparator.comparing(Produto::getDescricao);
        java.util.List<Produto> lista;

        lista = new java.util.ArrayList<>(produtos);
        new OrdenadorBubbleSort<Produto>().ordenar(lista, porDescricao);
        System.out.println("BubbleSort por descrição: " + lista);

        lista = new java.util.ArrayList<>(produtos);
        new OrdenadorInsertionSort<Produto>().ordenar(lista, porDescricao);
        System.out.println("InsertionSort por descrição: " + lista);

        lista = new java.util.ArrayList<>(produtos);
        new OrdenadorHeapSort<Produto>().ordenar(lista, porDescricao);
        System.out.println("HeapSort por descrição: " + lista);

        lista = new java.util.ArrayList<>(produtos);
        new OrdenadorQuickSort<Produto>().ordenar(lista, porDescricao);
        System.out.println("QuickSort por descrição: " + lista);

        // Benchmark simples (tempo médio de 3 execuções) em uma lista maior
        java.util.List<Produto> dados = new java.util.ArrayList<>();
        for(int i=0; i<5000; i++){
            int id = i;
            double preco = 1.0 + (i % 100) * 0.1;
            double margem = 0.1 + (i % 5) * 0.1;
            String nome = "Item " + (char)('A' + (i % 26)) + " " + i;
            dados.add(new Produto(id, nome, preco, margem));
        }
        System.out.println("\nBenchmark (por descrição, média de 3 execuções):");
        benchmark("BubbleSort", new OrdenadorBubbleSort<Produto>(), dados, porDescricao, 3);
        benchmark("InsertionSort", new OrdenadorInsertionSort<Produto>(), dados, porDescricao, 3);
        benchmark("HeapSort", new OrdenadorHeapSort<Produto>(), dados, porDescricao, 3);
        benchmark("MergeSort", new OrdenadorMergeSort<Produto>(), dados, porDescricao, 3);
        benchmark("QuickSort", new OrdenadorQuickSort<Produto>(), dados, porDescricao, 3);
    }

    private static void benchmark(String nome,
                                  Ordenador<Produto> ordenador,
                                  java.util.List<Produto> base,
                                  java.util.Comparator<Produto> comp,
                                  int repeticoes){
        long total = 0L;
        for(int r=0; r<repeticoes; r++){
            java.util.List<Produto> copia = new java.util.ArrayList<>(base);
            long ini = System.nanoTime();
            ordenador.ordenar(copia, comp);
            long fim = System.nanoTime();
            total += (fim - ini);
        }
        long mediaNs = total / Math.max(1, repeticoes);
        double mediaMs = mediaNs / 1_000_000.0;
        System.out.printf("%s: %.3f ms\n", nome, mediaMs);
    }
}
