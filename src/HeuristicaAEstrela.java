import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class HeuristicaAEstrela {
    private final Mapa mapa;

    public HeuristicaAEstrela(Mapa mapa) {
        if (mapa == null) {
            throw new IllegalArgumentException("O mapa nao pode ser nulo.");
        }
        this.mapa = mapa;
    }

    public List<Posicao> encontrarCaminho(
            Posicao origem,
            Posicao destino) {

        if (origem == null || destino == null
                || !mapa.podePassar(origem.getX(), origem.getY())
                || !mapa.podePassar(destino.getX(), destino.getY())) {
            return Collections.emptyList();
        }

        PriorityQueue<No> abertos = new PriorityQueue<No>(11, new Comparator<No>() {
            @Override
            public int compare(No primeiro, No segundo) {
                if (primeiro.getCustoF() < segundo.getCustoF()) {
                    return -1;
                }
                if (primeiro.getCustoF() > segundo.getCustoF()) {
                    return 1;
                }
                return 0;
            }
        });

        Set<Posicao> fechados = new HashSet<Posicao>();

        Map<Posicao, Integer> melhoresCustos = new HashMap<Posicao, Integer>();

        No noInicial = new No(
                origem,
                null,
                0,
                distanciaManhattan(origem, destino));

        abertos.add(noInicial);
        melhoresCustos.put(origem, 0);

        while (!abertos.isEmpty()) {
            No atual = abertos.poll();

            Posicao posicaoAtual = atual.getPosicao();

            if (posicaoAtual.equals(destino)) {
                return reconstruirCaminho(atual);
            }

            fechados.add(posicaoAtual);

            for (Posicao vizinho : obterVizinhos(posicaoAtual)) {

                if (fechados.contains(vizinho)) {
                    continue;
                }

                int novoCustoG = atual.getCustoG() + 1;

                Integer melhorCusto = melhoresCustos.get(vizinho);

                if (melhorCusto == null ||
                        novoCustoG < melhorCusto) {

                    melhoresCustos.put(
                            vizinho,
                            novoCustoG);

                    int custoH = distanciaManhattan(
                            vizinho,
                            destino);

                    No novoNo = new No(
                            vizinho,
                            atual,
                            novoCustoG,
                            custoH);

                    abertos.add(novoNo);
                }
            }
        }

        // Não existe caminho
        return Collections.emptyList();
    }

    private List<Posicao> reconstruirCaminho(No no) {

        List<Posicao> caminho = new ArrayList<Posicao>();

        while (no != null) {
            caminho.add(no.getPosicao());
            no = no.getPai();
        }

        Collections.reverse(caminho);

        return caminho;
    }

    private int distanciaManhattan(
            Posicao a,
            Posicao b) {

        return Math.abs(a.getX() - b.getX())
                + Math.abs(a.getY() - b.getY());
    }

    private List<Posicao> obterVizinhos(
            Posicao posicao) {

        List<Posicao> vizinhos = new ArrayList<Posicao>();

        int x = posicao.getX();
        int y = posicao.getY();

        adicionarSePossivel(vizinhos, x + 1, y);
        adicionarSePossivel(vizinhos, x - 1, y);
        adicionarSePossivel(vizinhos, x, y + 1);
        adicionarSePossivel(vizinhos, x, y - 1);

        return vizinhos;
    }

    private void adicionarSePossivel(
            List<Posicao> vizinhos,
            int x,
            int y) {

        if (mapa.podePassar(x, y)) {
            vizinhos.add(new Posicao(x, y));
        }
    }
}
