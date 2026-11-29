import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

/**
 * Apresenta a janela da simulação e encaminha a entrada de comandos.
 * @author David J. Barnes and Michael Kolling and Luiz Merschmann
 */
public class JanelaSimulacao extends JFrame {
    private static final long serialVersionUID = 1L;
    /** Modelo de mapa representado na janela. */
    private final Mapa mapa;
    /** Componente responsável pelo desenho do mapa. */
    private final VisaoMapa visaoMapa;
    /** Valor exibido para as tentativas restantes. */
    private final JLabel tentativasValor;
    /** Valor exibido para a durabilidade restante da chave. */
    private final JLabel durabilidadeValor;
    /** Nome do ambiente atual exibido na janela. */
    private final JLabel localizacaoValor;
    /** Nomes dos ambientes acessíveis a partir da posição atual. */
    private final JLabel saidasValor;
    /** Área de texto das dicas encontradas. */
    private final JTextArea dicasEncontradas;
    /** Histórico textual da partida. */
    private final JTextArea mensagens;
    /** Campo em que o jogador digita comandos. */
    private final JTextField campoComando;
    /** Ação que encaminha o comando digitado para o controlador. */
    private ActionListener acaoComando;

    /**
     * Cria e exibe a janela associada ao mapa.
     *
     * @param mapa mapa que será desenhado
     * @throws IllegalArgumentException se o mapa for nulo
     */
    public JanelaSimulacao(Mapa mapa) {
        if (mapa == null) {
            throw new IllegalArgumentException("O mapa nao pode ser nulo.");
        }

        this.mapa = mapa;
        visaoMapa = new VisaoMapa(mapa.getLargura(), mapa.getAltura());
        tentativasValor = new JLabel("--");
        durabilidadeValor = new JLabel("Ainda nao encontrada");
        localizacaoValor = new JLabel("Aguardando inicio");
        saidasValor = new JLabel("--");
        dicasEncontradas = new JTextArea();
        mensagens = new JTextArea();
        campoComando = new JTextField();

        JPanel painelPrincipal = new JPanel(new BorderLayout(8, 8));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        painelPrincipal.add(criarPainelEstatisticas(), BorderLayout.WEST);
        painelPrincipal.add(visaoMapa, BorderLayout.CENTER);
        painelPrincipal.add(criarPainelDicas(), BorderLayout.EAST);
        painelPrincipal.add(criarPainelMensagens(), BorderLayout.SOUTH);
        getContentPane().add(painelPrincipal);
        setTitle("World of Zuul");
        setSize(950, 650);
        setMinimumSize(new Dimension(800, 560));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        executarAcao();
    }

    private JPanel criarPainelEstatisticas() {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBorder(BorderFactory.createTitledBorder("Estado do jogo"));
        painel.setPreferredSize(new Dimension(175, 0));
        painel.add(new JLabel("Tentativas restantes:"));
        painel.add(tentativasValor);
        painel.add(Box.createVerticalStrut(18));
        painel.add(new JLabel("Durabilidade da chave:"));
        painel.add(durabilidadeValor);
        painel.add(Box.createVerticalStrut(18));
        painel.add(new JLabel("Ambiente atual:"));
        painel.add(localizacaoValor);
        painel.add(Box.createVerticalStrut(8));
        painel.add(new JLabel("Saidas:"));
        painel.add(saidasValor);
        return painel;
    }

    private JPanel criarPainelDicas() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBorder(BorderFactory.createTitledBorder("Dicas encontradas"));
        painel.setPreferredSize(new Dimension(205, 0));
        dicasEncontradas.setEditable(false);
        dicasEncontradas.setLineWrap(true);
        dicasEncontradas.setWrapStyleWord(true);
        painel.add(new JScrollPane(dicasEncontradas), BorderLayout.CENTER);
        return painel;
    }

    private JPanel criarPainelMensagens() {
        JPanel painel = new JPanel(new BorderLayout(4, 4));
        mensagens.setEditable(false);
        mensagens.setLineWrap(true);
        mensagens.setWrapStyleWord(true);
        mensagens.setRows(10);
        mensagens.setText("");
        JScrollPane areaMensagens = new JScrollPane(mensagens);
        areaMensagens.setPreferredSize(new Dimension(400, 220));
        painel.setPreferredSize(new Dimension(0, 235));
        painel.add(areaMensagens, BorderLayout.CENTER);
        painel.add(campoComando, BorderLayout.SOUTH);
        campoComando.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                String comando = campoComando.getText();
                if (comando.length() == 0) {
                    return;
                }
                mensagens.append("> " + comando + "\n");
                campoComando.setText("");
                if (acaoComando != null) {
                    acaoComando.actionPerformed(new ActionEvent(
                            JanelaSimulacao.this, ActionEvent.ACTION_PERFORMED, comando));
                } else {
                    mensagens.append("A entrada de comandos sera conectada ao jogo na etapa de integracao.\n");
                }
            }
        });
        return painel;
    }

    /**
     * Define a ação executada ao enviar um comando.
     *
     * @param acaoComando ação que processará o comando digitado
     */
    public void definirAcaoComando(ActionListener acaoComando) {
        this.acaoComando = acaoComando;
    }

    /**
     * Habilita ou desabilita o campo de comando.
     *
     * @param habilitada {@code true} para aceitar entrada
     */
    public void definirEntradaHabilitada(boolean habilitada) {
        campoComando.setEnabled(habilitada);
    }

    /**
     * Atualiza as informações da partida exibidas no painel lateral.
     *
     * @param tentativas tentativas de abertura restantes
     * @param durabilidadeChave durabilidade restante da chave, ou valor negativo se ainda não encontrada
     * @param localizacao nome do ambiente atual
     * @param saidas nomes dos ambientes acessíveis
     */
    public void atualizarInformacoes(int tentativas, int durabilidadeChave,
            String localizacao, String saidas) {
        tentativasValor.setText(String.valueOf(tentativas));
        if (durabilidadeChave < 0) {
            durabilidadeValor.setText("Ainda nao encontrada");
        } else {
            durabilidadeValor.setText(String.valueOf(durabilidadeChave));
        }
        atualizarLocalizacao(localizacao, saidas);
    }

    /**
     * Atualiza o ambiente atual e seus destinos acessíveis.
     *
     * @param localizacao nome do ambiente atual
     * @param saidas nomes dos destinos
     */
    public void atualizarLocalizacao(String localizacao, String saidas) {
        localizacaoValor.setText(localizacao);
        saidasValor.setText(saidas);
    }

    /**
     * Acrescenta uma dica à área de dicas encontradas.
     *
     * @param dica texto da dica
     */
    public void adicionarDicaEncontrada(String dica) {
        if (dicasEncontradas.getText().length() > 0) {
            dicasEncontradas.append("\n\n");
        }
        dicasEncontradas.append(dica);
    }

    /**
     * Acrescenta uma mensagem ao histórico e rola até o final.
     *
     * @param mensagem texto a exibir
     */
    public void adicionarMensagem(String mensagem) {
        mensagens.append(mensagem + "\n");
        mensagens.setCaretPosition(mensagens.getDocument().getLength());
    }

    /**
     * Exibe a mensagem final e desabilita o campo de comando.
     *
     * @param mensagem mensagem de encerramento
     */
    public void encerrarJogo(String mensagem) {
        adicionarMensagem(mensagem);
        campoComando.setEnabled(false);
    }

    /**
     * Mostra o estado atual do mapa.
     */
    public void executarAcao() {
        visaoMapa.preparePaint();
        for (int x = 0; x < mapa.getLargura(); x++) {
            for (int y = 0; y < mapa.getAltura(); y++) {
                if (mapa.getJogador(x, y) != null) {
                    Jogador jogador = mapa.getJogador(x, y);
                    Posicao localizacao = jogador.getPosicaoOrigem();
                    visaoMapa.desenharImagem(
                            localizacao.getX(), localizacao.getY(), jogador.getImagem());
                } else if (mapa.getParede(x, y) != null) {
                    Parede parede = mapa.getParede(x, y);
                    Posicao localizacao = parede.getPosicaoOrigem();
                    visaoMapa.desenharImagem(
                            localizacao.getX(), localizacao.getY(), parede.getImagem());
                } else if (mapa.getLetra(x, y) != null) {
                    Letra letra = mapa.getLetra(x, y);
                    Posicao localizacao = letra.getPosicaoOrigem();
                    visaoMapa.desenharImagem(
                            localizacao.getX(), localizacao.getY(), letra.getImagem());
                }
            }
        }
        visaoMapa.repaint();
    }

    /**
     * Fornece uma visualizacao grafica do mapa. Esta eh
     * uma classe interna que define os componentes da GUI.
     * Ela contém alguns detalhes mais avancados sobre GUI
     * que voce pode ignorar para realizacao do seu trabalho.
     */
    private class VisaoMapa extends JPanel {
        private static final long serialVersionUID = 1L;
        private static final int VIEW_SCALING_FACTOR = 6;

        private final int larguraMapa;
        private final int alturaMapa;
        private int xScale;
        private int yScale;
        private Dimension tamanho;
        private Graphics g;
        private Image imagemMapa;

        /**
         * Cria um novo componente VisaoMapa.
         */
        public VisaoMapa(int largura, int altura) {
            larguraMapa = largura;
            alturaMapa = altura;
            setBackground(Color.WHITE);
            tamanho = new Dimension(0, 0);
        }

        /**
         * Informa para o gerenciador GUI o tamanho.
         */
        @Override
        public Dimension getPreferredSize() {
            return new Dimension(larguraMapa * VIEW_SCALING_FACTOR,
                    alturaMapa * VIEW_SCALING_FACTOR);
        }

        /**
         * Prepara para um novo ciclo de exibicao. Uma vez que o componente
         * pode ser redimensionado, calcula o "fator de escala" novamente.
         */
        public void preparePaint() {
            if (!tamanho.equals(getSize())) {
                tamanho = getSize();
                imagemMapa = visaoMapa.createImage(tamanho.width, tamanho.height);
                g = imagemMapa.getGraphics();

                xScale = tamanho.width / larguraMapa;
                if (xScale < 1) {
                    xScale = VIEW_SCALING_FACTOR;
                }
                yScale = tamanho.height / alturaMapa;
                if (yScale < 1) {
                    yScale = VIEW_SCALING_FACTOR;
                }
            }
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, tamanho.width, tamanho.height);
            g.setColor(Color.GRAY);
            for (int i = 0, x = 0; x < tamanho.width; i++, x = i * xScale) {
                g.drawLine(x, 0, x, tamanho.height - 1);
            }
            for (int i = 0, y = 0; y < tamanho.height; i++, y = i * yScale) {
                g.drawLine(0, y, tamanho.width - 1, y);
            }
        }

        /**
         * Desenha a imagem para um determinado item.
         */
        public void desenharImagem(int x, int y, Image image) {
            g.drawImage(image, x * xScale + 1, y * yScale + 1,
                    xScale - 1, yScale - 1, this);
        }

        /**
         * O componente VisaoMapa precisa ser reexibido. Copia a
         * imagem interna para a tela.
         */
        @Override
        public void paintComponent(Graphics g) {
            if (imagemMapa != null) {
                g.drawImage(imagemMapa, 0, 0, null);
            }
        }
    }
}
