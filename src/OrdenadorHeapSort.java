import java.util.Comparator;
import java.util.List;

/**
 * Implementação do modelo de Ordenação Polimórfica usando Heap Sort.
 *
 * Características:
 * - Não estável; O(n log n) no pior caso; espaço O(1) extra.
 * - Bom desempenho e baixo uso de memória.
 */
public class OrdenadorHeapSort<T> implements Ordenador<T> {

    /**
     * Ordena in-place usando Heap Sort (máximo-heap).
     */
    @Override
    public void ordenar(List<T> itens, Comparator<T> comparator) {
        if(itens==null || itens.size()<=1) return;
        int n = itens.size();
        // Construir heap máximo
        for(int i=n/2-1; i>=0; i--){
            heapify(itens, n, i, comparator);
        }
        // Extrair um a um
        for(int i=n-1; i>0; i--){
            T tmp = itens.get(0);
            itens.set(0, itens.get(i));
            itens.set(i, tmp);
            heapify(itens, i, 0, comparator);
        }
    }

    private void heapify(List<T> itens, int heapSize, int root, Comparator<T> comparator){
        int maior = root;
        int esquerda = 2*root + 1;
        int direita = 2*root + 2;

        if(esquerda < heapSize && comparator.compare(itens.get(esquerda), itens.get(maior)) > 0){
            maior = esquerda;
        }
        if(direita < heapSize && comparator.compare(itens.get(direita), itens.get(maior)) > 0){
            maior = direita;
        }
        if(maior != root){
            T tmp = itens.get(root);
            itens.set(root, itens.get(maior));
            itens.set(maior, tmp);
            heapify(itens, heapSize, maior, comparator);
        }
    }
}


