import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Implementação do modelo de Ordenação Polimórfica usando Merge Sort.
 *
 * Características:
 * - Estável: mantém a ordem relativa de elementos "iguais" segundo o {@code Comparator}.
 * - Complexidade: O(n log n) no pior caso; espaço O(n) para o arranjo auxiliar.
 * - Polimorfismo: o critério de ordenação é externo (Comparator), desacoplando dados do algoritmo.
 */
public class OrdenadorMergeSort<T> implements Ordenador<T> {

    /**
     * Ordena a lista dada, in-place, usando Merge Sort estável.
     */
    @Override
    public void ordenar(List<T> itens, Comparator<T> comparator) {
        if(itens==null || itens.size()<=1) return;
        List<T> aux = new ArrayList<>(itens);
        mergeSort(aux, itens, 0, itens.size(), comparator);
    }

    /**
     * Divide e conquista: alterna papéis de origem/destino para minimizar cópias.
     */
    private void mergeSort(List<T> src, List<T> dst, int start, int end, Comparator<T> comparator){
        int size = end - start;
        if(size <= 1) return;

        int mid = start + size/2;
        mergeSort(dst, src, start, mid, comparator);
        mergeSort(dst, src, mid, end, comparator);
        merge(src, dst, start, mid, end, comparator);
    }

    /**
     * Intercala duas metades já ordenadas em {@code src} para {@code dst}.
     */
    private void merge(List<T> src, List<T> dst, int start, int mid, int end, Comparator<T> comparator){
        int i = start;
        int j = mid;
        for(int k=start; k<end; k++){
            if(i<mid && (j>=end || comparator.compare(src.get(i), src.get(j)) <= 0)){
                dst.set(k, src.get(i++));
            } else {
                dst.set(k, src.get(j++));
            }
        }
    }
}


