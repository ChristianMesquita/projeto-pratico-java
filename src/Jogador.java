import java.awt.Image;
import javax.swing.ImageIcon;

/**
 * Representa o jogador animado no mapa.
 * @author David J. Barnes and Michael Kolling and Luiz Merschmann
 */
public class Jogador {
    private Posicao posicaoOrigem;
    private Posicao posicaoDestino;
    private final Image imagem;

    /** Cria o jogador sem posição inicial definida. */
    public Jogador() {
        posicaoDestino = null;
        imagem = new ImageIcon(getClass().getResource("/Imagens/pessoa.png")).getImage();
    }
    
    /**
     * Cria o jogador na posição indicada.
     *
     * @param localizacao posição inicial
     * @throws IllegalArgumentException se a posição for nula
     */
    public Jogador(Posicao localizacao) {
        if (localizacao == null) {
            throw new IllegalArgumentException("A posicao do jogador nao pode ser nula.");
        }
        this.posicaoOrigem = localizacao;
        posicaoDestino = null;
        imagem = new ImageIcon(getClass().getResource("/Imagens/pessoa.png")).getImage();
    }

    /**
     * Retorna a posição atual do jogador.
     *
     * @return posição de origem registrada
     */
    public Posicao getPosicaoOrigem() {
        return posicaoOrigem;
    }

    /**
     * Retorna o destino atual da animação.
     *
     * @return posição de destino ou {@code null} se não houver movimento
     */
    public Posicao getPosicaoDestino() {
        return posicaoDestino;
    }
    
    /**
     * Retorna a imagem usada para desenhar o jogador.
     *
     * @return imagem do jogador
     */
    public Image getImagem() {
        return imagem;
    }

    /**
     * Define a posição atual do jogador.
     *
     * @param localizacaoAtual nova posição de origem
     */
    public void setPosicaoOrigem(Posicao localizacaoAtual) {
        this.posicaoOrigem = localizacaoAtual;
    }

    /**
     * Define o destino para o qual o jogador será animado.
     *
     * @param localizacaoDestino posição de destino
     */
    public void setPosicaoDestino(Posicao localizacaoDestino) {
        this.posicaoDestino = localizacaoDestino;
    }
    
    /**
     * Atualiza a posição atual durante um passo da animação.
     *
     * @param proximaLocalizacao próxima posição do caminho
     */
    public void executarAcao(Posicao proximaLocalizacao) {
        Posicao destino = getPosicaoDestino();
        if(destino != null){
            setPosicaoOrigem(proximaLocalizacao);
        }
    } 
}
