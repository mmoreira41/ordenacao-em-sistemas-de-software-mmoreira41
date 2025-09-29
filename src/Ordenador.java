import java.util.Comparator;
import java.util.List;

/**
 * Modelo de Ordenação Polimórfica (Strategy).
 *
 * Ideia principal:
 * - O "como ordenar" é encapsulado por implementações de {@code Ordenador}.
 * - O "o que ordenar" e "qual critério" são definidos externamente, via {@link Comparator}.
 * - Assim, trocamos o algoritmo sem alterar o código cliente (ex.: {@code Catalogo}).
 *
 * Contrato:
 * - Implementações devem ordenar a lista recebida IN-PLACE (o próprio objeto {@code List}).
 * - A ordenação é guiada exclusivamente pelo {@code Comparator} passado.
 * - Implementações podem ter diferentes complexidades/estabilidades.
 *
 * Como estender:
 * - Crie uma classe que implemente {@code Ordenador<T>} (ex.: {@code OrdenadorMergeSort}).
 * - Utilize o {@code comparator} para comparar elementos durante o algoritmo.
 */
public interface Ordenador<T> {
    /**
     * Ordena a lista in-place segundo o {@link Comparator} informado.
     * @param itens Lista mutável a ser ordenada (não nula)
     * @param comparator Critério de ordenação (não nulo)
     */
    void ordenar(List<T> itens, Comparator<T> comparator);
}


