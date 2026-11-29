import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.Timer;

/**
 * Responsavel pela simulacao.
 * @author David J. Barnes and Michael Kolling and Luiz Merschmann
 */
public class Simulacao {
    private static final int INTERVALO_ANIMACAO = 100;

    private final Jogador jogador;
    private final JanelaSimulacao janelaSimulacao;
    private final Mapa mapa;
    private Timer animacao;

    public Simulacao() {
        mapa = new Mapa();
        jogador = new Jogador(new Posicao(4, 15));
        mapa.adicionarItem(jogador);
        janelaSimulacao = new JanelaSimulacao(mapa);
        janelaSimulacao.atualizarLocalizacao("Sala de TV", "Sala de Jantar");
        janelaSimulacao.adicionarMensagem("Voce esta na Sala de TV da casa mal-assombrada.");
        janelaSimulacao.adicionarMensagem("Saidas: Sala de Jantar");
    }

    public void definirAcaoComando(ActionListener acaoComando) {
        janelaSimulacao.definirAcaoComando(acaoComando);
    }

    public void atualizarInformacoes(int tentativas, int durabilidadeChave,
            String localizacao, String saidas) {
        janelaSimulacao.atualizarInformacoes(tentativas, durabilidadeChave, localizacao, saidas);
    }

    public void atualizarLocalizacao(String localizacao, String saidas) {
        janelaSimulacao.atualizarLocalizacao(localizacao, saidas);
    }

    public void adicionarDicaEncontrada(String dica) {
        janelaSimulacao.adicionarDicaEncontrada(dica);
    }

    public void adicionarMensagem(String mensagem) {
        janelaSimulacao.adicionarMensagem(mensagem);
    }

    public void encerrarJogo(String mensagem) {
        janelaSimulacao.encerrarJogo(mensagem);
    }

    public void executarSimulacao(final Posicao origem, final Posicao destino) {
        if (origem == null || destino == null) {
            throw new IllegalArgumentException("Origem e destino devem ser informados.");
        }
        if (animacao != null && animacao.isRunning()) {
            return;
        }
        if (!mapa.podePassar(origem.getX(), origem.getY())
                || !mapa.podePassar(destino.getX(), destino.getY())) {
            janelaSimulacao.adicionarMensagem("Origem e destino devem estar em celulas livres do mapa.");
            return;
        }

        if (jogador.getPosicaoOrigem() != null) {
            mapa.removerItem(jogador);
        }
        jogador.setPosicaoOrigem(origem);
        jogador.setPosicaoDestino(destino);
        mapa.adicionarItem(jogador);
        janelaSimulacao.executarAcao();

        final List<Posicao> caminho = mapa.encontrarCaminho(origem, destino);
        if (caminho.isEmpty()) {
            janelaSimulacao.adicionarMensagem("Nao foi possivel encontrar um caminho para o destino.");
            return;
        }
        if (caminho.size() == 1) {
            janelaSimulacao.adicionarMensagem("Movimentacao concluida.");
            return;
        }

        animacao = new Timer(INTERVALO_ANIMACAO, new ActionListener() {
            private int indice = 1;

            @Override
            public void actionPerformed(ActionEvent evento) {
                if (indice >= caminho.size()) {
                    ((Timer) evento.getSource()).stop();
                    animacao = null;
                    janelaSimulacao.adicionarMensagem("Movimentacao concluida.");
                    return;
                }

                executarUmPasso(caminho.get(indice));
                indice++;
            }
        });
        animacao.start();
    }

    private void executarUmPasso(Posicao proximaLocalizacao) {
        jogador.executarAcao(proximaLocalizacao);
        mapa.atualizarMapa(jogador);
        janelaSimulacao.executarAcao();
    }
}
