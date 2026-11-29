/** Nó de busca A* com posição, predecessor e custos associados. */
public class No {

    private final Posicao posicao;
    private final No pai;

    private final int custoG;
    private final int custoH;

    /**
     * Cria um nó da busca.
     *
     * @param posicao posição representada pelo nó
     * @param pai nó predecessor no caminho
     * @param custoG custo acumulado desde a origem
     * @param custoH estimativa do custo até o destino
     * @throws IllegalArgumentException se a posição for nula ou algum custo for negativo
     */
    public No(Posicao posicao, No pai, int custoG, int custoH) {
        if (posicao == null) {
            throw new IllegalArgumentException("A posicao do no nao pode ser nula.");
        }
        if (custoG < 0 || custoH < 0) {
            throw new IllegalArgumentException("Os custos nao podem ser negativos.");
        }
        this.posicao = posicao;
        this.pai = pai;
        this.custoG = custoG;
        this.custoH = custoH;
    }

    /**
     * Retorna a posição representada pelo nó.
     *
     * @return posição no mapa
     */
    public Posicao getPosicao() {
        return posicao;
    }

    /**
     * Retorna o nó predecessor no caminho.
     *
     * @return nó pai, ou {@code null} para o nó inicial
     */
    public No getPai() {
        return pai;
    }

    /**
     * Retorna o custo acumulado desde a origem.
     *
     * @return custo G
     */
    public int getCustoG() {
        return custoG;
    }

    /**
     * Retorna a estimativa do custo até o destino.
     *
     * @return custo H
     */
    public int getCustoH() {
        return custoH;
    }

    /**
     * Retorna a soma dos custos G e H.
     *
     * @return custo total estimado
     */
    public int getCustoF() {
        return custoG + custoH;
    }
}
