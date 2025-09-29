import java.text.NumberFormat;

/** 
 * MIT License
 *
 * Copyright(c) 2025 João Caram <caram@pucminas.br>
 *
 * Domínio: Entidade simples representando um produto de papelaria.
 * - Participa do modelo de Ordenação Polimórfica por expor getters usados em Comparators.
 * - Campos relevantes para ordenação: {@code id} (numérico) e {@code descricao} (texto).
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

public class Produto {
    private static final double MARGEM_PADRAO = 0.2;
    private int id;
    private String descricao;
    private double precoCusto;
    private double margemLucro;
     
    
        
    /**
     * Inicializador privado. Os valores default em caso de erro são:
     * "Produto sem descrição", R$0.01, 1 unidade, 0 unidades 
     * @param desc Descrição do produto (mínimo 3 caracteres)
     * @param precoCusto Preço do produto (mínimo 0.01)
     * @param quant Quantidade atual no estoque (mínimo 0)
     * @param estoqueMinimo Estoque mínimo (mínimo 0)
     * @param validade Data de validade passada como parâmetro
     */
    /**
     * Inicializa campos essenciais do produto.
     * Valida regras mínimas de domínio.
     */
    private void init(String desc, double precoCusto, double margemLucro){
               
        if(desc.length()<3 ||precoCusto<=0||margemLucro<=0)
            throw new IllegalArgumentException("Valores inválidos para o produto");
        this.id = 0; // compatível com versões antigas, quando id não era obrigatório
        descricao = desc;
        this.precoCusto = precoCusto;
        this.margemLucro = margemLucro;
    }

    /**
     * Inicializador com id.
     * @param id Identificador único (>= 0)
     * @param desc Descrição do produto (mínimo 3 caracteres)
     * @param precoCusto Preço do produto (mínimo 0.01)
     * @param margemLucro Margem de lucro (0 < margem < infinito)
     */
    /**
     * Inicializa o produto com id explícito (>=0).
     */
    private void init(int id, String desc, double precoCusto, double margemLucro){
        if(id<0)
            throw new IllegalArgumentException("Id inválido para o produto");
        init(desc, precoCusto, margemLucro);
        this.id = id;
    }

    /**
     * Construtor completo. Os valores default em caso de erro são:
     * "Produto sem descrição", R$0.01, 1 unidade, 0 unidades 
     * @param desc Descrição do produto (mínimo 3 caracteres)
     * @param preco Preço do produto (mínimo 0.01)
     * @param quant Quantidade atual no estoque (mínimo 0)
     * @param estoqueMinimo Estoque mínimo (mínimo 0)
     * @param validade Data de validade passada como parâmetro
     */
    /**
     * Construtor completo sem id (compatível com versões antigas).
     */
    public Produto(String desc, double precoCusto, double margemLucro){
        init(desc, precoCusto, margemLucro);
    }

    /**
     * Construtor sem estoque mínimo - fica considerado como 0. 
     * Os valores default em caso de erro são:
     * "Produto sem descrição", R$0.01, 1 unidade, 0 unidades 
     * @param desc Descrição do produto (mínimo 3 caracteres)
     * @param preco Preço do produto (mínimo 0.01)
     * @param quant Quantidade atual no estoque (mínimo 0)
     * @param validade Data de validade passada como parâmetro
     */
    /**
     * Construtor com margem padrão e sem id explícito.
     */
    public Produto(String desc, double precoCusto){
        init(desc, precoCusto, MARGEM_PADRAO);
    }

    /**
     * Construtor com id especificado.
     */
    public Produto(int id, String desc, double precoCusto, double margemLucro){
        init(id, desc, precoCusto, margemLucro);
    }

    /**
     * Construtor com id e margem padrão.
     */
    public Produto(int id, String desc, double precoCusto){
        init(id, desc, precoCusto, MARGEM_PADRAO);
    }

    /**
     * Retorna o valor de venda do produto, considerando seu preço de custo e margem de lucro
     * @return Valor de venda do produto (double, positivo)
     */
    /**
     * Valor de venda = preço de custo * (1 + margem de lucro)
     */
    public double valorDeVenda(){
        return precoCusto * (1+margemLucro);
    }        
    
    /**
     * Retorna o id do produto
     */
    /**
     * Getter usado por comparadores e buscas em {@code Catalogo}.
     */
    public int getId(){
        return id;
    }

    /**
     * Retorna a descrição do produto
     */
    /**
     * Getter usado por comparadores e buscas por prefixo.
     */
    public String getDescricao(){
        return descricao;
    }


    /**
     * Descrição em string do produto, contendo sua descrição e o valor de venda.
     *  @return String com o formato:
     * [NOME]: R$ [VALOR DE VENDA]
     */
    @Override
    public String toString(){
        NumberFormat moeda = NumberFormat.getCurrencyInstance();
        
        return String.format("NOME: %s: %s", descricao, moeda.format(valorDeVenda()));
    }
}
