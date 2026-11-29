import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.SwingUtilities;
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
        jogador = new Jogador();
        janelaSimulacao = new JanelaSimulacao(mapa);
    }

    public void executarSimulacao(final Posicao origem, final Posicao destino) {
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    executarSimulacao(origem, destino);
                }
            });
            return;
        }

        if (origem == null || destino == null) {
            throw new IllegalArgumentException("Origem e destino devem ser informados.");
        }
        if (animacao != null && animacao.isRunning()) {
            return;
        }
        if (!mapa.podePassar(origem.getX(), origem.getY())
                || !mapa.podePassar(destino.getX(), destino.getY())) {
            System.out.println("Origem e destino devem estar em celulas livres do mapa.");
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
            System.out.println("Nao foi possivel encontrar um caminho para o destino.");
            return;
        }
        if (caminho.size() == 1) {
            System.out.println("Movimentacao concluida.");
            return;
        }

        animacao = new Timer(INTERVALO_ANIMACAO, new ActionListener() {
            private int indice = 1;

            @Override
            public void actionPerformed(ActionEvent evento) {
                if (indice >= caminho.size()) {
                    ((Timer) evento.getSource()).stop();
                    animacao = null;
                    System.out.println("Movimentacao concluida.");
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
