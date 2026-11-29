import java.io.File;
import java.io.FileNotFoundException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import javax.swing.Timer;

/**
 * Coordena a animação do jogador e atualiza a interface gráfica.
 * @author David J. Barnes and Michael Kolling and Luiz Merschmann
 */
public class Simulacao {
    private static final int INTERVALO_ANIMACAO = 100;

    private final Jogador jogador;
    private final JanelaSimulacao janelaSimulacao;
    private final Mapa mapa;
    private final Map<String, Posicao> posicoesAmbientes;
    private Timer animacao;
    private ActionListener acaoFimMovimento;

    /** Carrega o mapa e posições dos ambientes e cria a janela da simulação. */
    public Simulacao() {
        mapa = new Mapa();
        posicoesAmbientes = carregarPosicoesAmbientes();
        Posicao posicaoInicial = posicoesAmbientes.get("sala_tv");
        if (posicaoInicial == null) {
            throw new IllegalStateException("A posicao da Sala TV nao foi configurada.");
        }
        jogador = new Jogador(posicaoInicial);
        mapa.adicionarItem(jogador);
        janelaSimulacao = new JanelaSimulacao(mapa);
    }

    private Map<String, Posicao> carregarPosicoesAmbientes() {
        File arquivo = new File("dadosDoJogo.txt");
        if (!arquivo.isFile()) {
            arquivo = new File("src/dadosDoJogo.txt");
        }
        if (!arquivo.isFile()) {
            throw new IllegalStateException("Nao foi encontrado o arquivo dadosDoJogo.txt.");
        }

        Map<String, Posicao> posicoes = new HashMap<String, Posicao>();
        try (Scanner leitor = new Scanner(arquivo, "UTF-8")) {
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                String[] campos = linha.split("\\|", -1);
                if (campos[0].equals("POSICAO_AMBIENTE")) {
                    if (campos.length != 4 || posicoes.containsKey(campos[1])) {
                        throw new IllegalStateException("Registro POSICAO_AMBIENTE invalido: " + linha);
                    }
                    int x = Integer.parseInt(campos[2]);
                    int y = Integer.parseInt(campos[3]);
                    if (!mapa.podePassar(x, y)) {
                        throw new IllegalStateException("Posicao de ambiente invalida: " + linha);
                    }
                    posicoes.put(campos[1], new Posicao(x, y));
                }
            }
        } catch (FileNotFoundException excecao) {
            throw new IllegalStateException("Nao foi possivel ler dadosDoJogo.txt.", excecao);
        } catch (NumberFormatException excecao) {
            throw new IllegalStateException("Ha uma coordenada de ambiente invalida.", excecao);
        }
        return posicoes;
    }

    /**
     * Inicia o movimento do jogador até a posição do ambiente indicado.
     *
     * @param idAmbiente identificador do ambiente de destino
     * @throws IllegalArgumentException se o ambiente não tiver posição no mapa
     */
    public void moverParaAmbiente(String idAmbiente) {
        Posicao destino = posicoesAmbientes.get(idAmbiente);
        if (destino == null) {
            throw new IllegalArgumentException("O ambiente nao possui posicao no mapa.");
        }
        janelaSimulacao.definirEntradaHabilitada(false);
        executarSimulacao(jogador.getPosicaoOrigem(), destino);
    }

    /**
     * Define a ação chamada quando a animação termina.
     *
     * @param acaoFimMovimento ação executada ao concluir o movimento
     */
    public void definirAcaoFimMovimento(ActionListener acaoFimMovimento) {
        this.acaoFimMovimento = acaoFimMovimento;
    }

    /**
     * Habilita ou desabilita a entrada de comandos.
     *
     * @param habilitada {@code true} para aceitar novos comandos
     */
    public void definirEntradaHabilitada(boolean habilitada) {
        janelaSimulacao.definirEntradaHabilitada(habilitada);
    }

    /**
     * Define a ação executada quando o usuário envia um comando.
     *
     * @param acaoComando ação que recebe o texto digitado
     */
    public void definirAcaoComando(ActionListener acaoComando) {
        janelaSimulacao.definirAcaoComando(acaoComando);
    }

    /**
     * Atualiza os dados de estado exibidos na janela.
     *
     * @param tentativas tentativas restantes
     * @param durabilidadeChave durabilidade restante, ou valor negativo se não encontrada
     * @param localizacao nome do ambiente atual
     * @param saidas nomes dos ambientes acessíveis
     */
    public void atualizarInformacoes(int tentativas, int durabilidadeChave,
            String localizacao, String saidas) {
        janelaSimulacao.atualizarInformacoes(tentativas, durabilidadeChave, localizacao, saidas);
    }

    /**
     * Atualiza o ambiente atual e as saídas exibidas.
     *
     * @param localizacao nome do ambiente atual
     * @param saidas nomes dos ambientes acessíveis
     */
    public void atualizarLocalizacao(String localizacao, String saidas) {
        janelaSimulacao.atualizarLocalizacao(localizacao, saidas);
    }

    /**
     * Acrescenta uma dica à área de dicas encontradas.
     *
     * @param dica texto da dica encontrada
     */
    public void adicionarDicaEncontrada(String dica) {
        janelaSimulacao.adicionarDicaEncontrada(dica);
    }

    /**
     * Acrescenta uma mensagem ao histórico exibido na janela.
     *
     * @param mensagem mensagem a exibir
     */
    public void adicionarMensagem(String mensagem) {
        janelaSimulacao.adicionarMensagem(mensagem);
    }

    /**
     * Exibe a mensagem final e desabilita a entrada de comandos.
     *
     * @param mensagem mensagem final da partida
     */
    public void encerrarJogo(String mensagem) {
        janelaSimulacao.encerrarJogo(mensagem);
    }

    /**
     * Calcula e anima o caminho do jogador entre duas posições.
     *
     * @param origem posição inicial
     * @param destino posição final
     * @throws IllegalArgumentException se alguma posição for nula
     */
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
            concluirMovimento();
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
            concluirMovimento();
            return;
        }
        if (caminho.size() == 1) {
            janelaSimulacao.adicionarMensagem("Movimentacao concluida.");
            concluirMovimento();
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
                    concluirMovimento();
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

    private void concluirMovimento() {
        if (acaoFimMovimento != null) {
            acaoFimMovimento.actionPerformed(new ActionEvent(
                    this, ActionEvent.ACTION_PERFORMED, "movimentoConcluido"));
        } else {
            janelaSimulacao.definirEntradaHabilitada(true);
        }
    }
}
