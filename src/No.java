public class No {

    private final Posicao posicao;
    private final No pai;

    private final int custoG;
    private final int custoH;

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

    public Posicao getPosicao() {
        return posicao;
    }

    public No getPai() {
        return pai;
    }

    public int getCustoG() {
        return custoG;
    }

    public int getCustoH() {
        return custoH;
    }

    public int getCustoF() {
        return custoG + custoH;
    }
}
