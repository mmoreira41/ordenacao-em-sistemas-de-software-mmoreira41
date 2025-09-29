import java.util.Comparator;
import java.util.List;

/**
 * Implementação do modelo de Ordenação Polimórfica usando Insertion Sort.
 *
 * Características:
 * - Estável; O(n^2) no pior caso, O(n) em listas quase ordenadas.
 * - Muito eficiente para entradas pequenas.
 */
public class OrdenadorInsertionSort<T> implements Ordenador<T> {

    /**
     * Ordena in-place usando Insertion Sort estável.
     */
    @Override
    public void ordenar(List<T> itens, Comparator<T> comparator) {
        if(itens==null || itens.size()<=1) return;
        for(int i=1; i<itens.size(); i++){
            T chave = itens.get(i);
            int j = i - 1;
            while(j >= 0 && comparator.compare(itens.get(j), chave) > 0){
                itens.set(j+1, itens.get(j));
                j--;
            }
            itens.set(j+1, chave);
        }
    }
}


