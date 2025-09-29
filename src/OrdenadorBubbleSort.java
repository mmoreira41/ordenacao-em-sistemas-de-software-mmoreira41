import java.util.Comparator;
import java.util.List;

/**
 * Implementação do modelo de Ordenação Polimórfica usando Bubble Sort.
 *
 * Características:
 * - Estável; simples, porém O(n^2) no pior e médio casos.
 * - Útil didaticamente ou em listas pequenas/quase ordenadas.
 */
public class OrdenadorBubbleSort<T> implements Ordenador<T> {

    /**
     * Ordena in-place usando Bubble Sort estável.
     */
    @Override
    public void ordenar(List<T> itens, Comparator<T> comparator) {
        if(itens==null || itens.size()<=1) return;
        int n = itens.size();
        boolean trocou;
        do{
            trocou = false;
            for(int j=0; j<n-1; j++){
                if(comparator.compare(itens.get(j), itens.get(j+1)) > 0){
                    T tmp = itens.get(j);
                    itens.set(j, itens.get(j+1));
                    itens.set(j+1, tmp);
                    trocou = true;
                }
            }
            n--; // último elemento já está na posição correta
        } while(trocou);
    }
}


