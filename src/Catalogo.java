import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Catálogo que adota Ordenação Polimórfica e mantém cópias pré-ordenadas.
 *
 * Estratégia:
 * - Recebe um {@link Ordenador} e ordena cópias por id e por descrição ao carregar os dados.
 * - Busca por id: O(log n) via busca binária sobre a lista por id.
 * - Busca por prefixo de descrição: O(log n + k), onde k é o número de correspondências consecutivas.
 *
 * Benefício:
 * - O critério/algoritmo de ordenação pode ser trocado sem mudar este código (Strategy).
 */
public class Catalogo {
    private final List<Produto> produtosOriginais;
    private final List<Produto> produtosPorId;
    private final List<Produto> produtosPorDescricao;

    /**
     * Constrói o catálogo e pré-ordena as cópias.
     * @param produtos Lista de origem (não é modificada)
     * @param ordenador Implementação de ordenação (Strategy)
     */
    public Catalogo(List<Produto> produtos, Ordenador<Produto> ordenador){
        this.produtosOriginais = new ArrayList<>(produtos);
        this.produtosPorId = new ArrayList<>(produtos);
        this.produtosPorDescricao = new ArrayList<>(produtos);

        ordenador.ordenar(this.produtosPorId, Comparator.comparingInt(Produto::getId));
        ordenador.ordenar(this.produtosPorDescricao, Comparator.comparing(Produto::getDescricao, String.CASE_INSENSITIVE_ORDER));
    }

    /**
     * Busca binária por id na lista pré-ordenada por id.
     * @return Produto correspondente ou null se não encontrado
     */
    public Produto buscarPorId(int id){
        int idx = buscaBinariaPorId(id);
        return idx>=0 ? produtosPorId.get(idx) : null;
    }

    /**
     * Retorna produtos cuja descrição inicia com o prefixo (case-insensitive).
     * Usa busca binária para achar o primeiro índice e depois varre até acabar o prefixo.
     */
    public List<Produto> buscarPorDescricaoPrefixo(String prefixo){
        if(prefixo==null) prefixo = "";
        String alvo = prefixo.toLowerCase();
        List<Produto> resultados = new ArrayList<>();
        // Busca binária para o primeiro índice onde a descrição começa com o prefixo
        int lo = 0, hi = produtosPorDescricao.size()-1, first = -1;
        while(lo<=hi){
            int mid = (lo+hi)>>>1;
            String desc = produtosPorDescricao.get(mid).getDescricao().toLowerCase();
            if(desc.startsWith(alvo)){
                first = mid;
                hi = mid-1;
            } else if(desc.compareTo(alvo) < 0){
                lo = mid+1;
            } else {
                hi = mid-1;
            }
        }
        if(first==-1) return resultados;
        // Varre para frente enquanto as descrições mantêm o prefixo
        for(int i=first; i<produtosPorDescricao.size(); i++){
            String desc = produtosPorDescricao.get(i).getDescricao().toLowerCase();
            if(desc.startsWith(alvo)) resultados.add(produtosPorDescricao.get(i));
            else break;
        }
        return resultados;
    }

    private int buscaBinariaPorId(int id){
        int lo = 0, hi = produtosPorId.size()-1;
        while(lo<=hi){
            int mid = (lo+hi)>>>1;
            int midId = produtosPorId.get(mid).getId();
            if(midId==id) return mid;
            if(midId < id) lo = mid+1; else hi = mid-1;
        }
        return -1;
    }

    /**
     * Retorna cópia da lista original (não ordenada pelo catálogo).
     */
    public List<Produto> getProdutosOriginais(){
        return new ArrayList<>(produtosOriginais);
    }

    /**
     * Retorna cópia da lista pré-ordenada por id.
     */
    public List<Produto> getProdutosPorId(){
        return new ArrayList<>(produtosPorId);
    }

    /**
     * Retorna cópia da lista pré-ordenada por descrição (case-insensitive).
     */
    public List<Produto> getProdutosPorDescricao(){
        return new ArrayList<>(produtosPorDescricao);
    }
}


