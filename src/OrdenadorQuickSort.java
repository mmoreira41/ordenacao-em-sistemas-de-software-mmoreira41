import java.util.Comparator;
import java.util.List;

/**
 * Implementação do modelo de Ordenação Polimórfica usando QuickSort.
 *
 * Características:
 * - Não estável; in-place; média O(n log n), pior caso O(n^2).
 * - Bom desempenho em geral; escolha de pivô impacta o pior caso.
 */
public class OrdenadorQuickSort<T> implements Ordenador<T> {

    /**
     * Ordena in-place usando QuickSort com partição de Hoare/modificada.
     */
    @Override
    public void ordenar(List<T> itens, Comparator<T> comparator) {
        if(itens==null || itens.size()<=1) return;
        quicksort(itens, 0, itens.size()-1, comparator);
    }

    private void quicksort(List<T> a, int lo, int hi, Comparator<T> c){
        if(lo >= hi) return;
        int i = lo, j = hi;
        T pivot = a.get((lo + hi) >>> 1);
        while(i <= j){
            while(c.compare(a.get(i), pivot) < 0) i++;
            while(c.compare(a.get(j), pivot) > 0) j--;
            if(i <= j){
                T tmp = a.get(i);
                a.set(i, a.get(j));
                a.set(j, tmp);
                i++; j--;
            }
        }
        if(lo < j) quicksort(a, lo, j, c);
        if(i < hi) quicksort(a, i, hi, c);
    }
}


