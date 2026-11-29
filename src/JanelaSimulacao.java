import java.awt.*;
import javax.swing.*;

/**
 * Fornece a visualizacao da simulacao
 * @author David J. Barnes and Michael Kolling and Luiz Merschmann
 */
public class JanelaSimulacao extends JFrame {
    private static final long serialVersionUID = 1L;
    private final Mapa mapa;
    private final VisaoMapa visaoMapa;

    public JanelaSimulacao(Mapa mapa) {
        if (mapa == null) {
            throw new IllegalArgumentException("O mapa nao pode ser nulo.");
        }

        this.mapa = mapa;
        visaoMapa = new VisaoMapa(mapa.getLargura(), mapa.getAltura());
        getContentPane().add(visaoMapa);
        setTitle("World of Zuul");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        executarAcao();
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
