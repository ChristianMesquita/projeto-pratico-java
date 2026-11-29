import java.awt.Image;
import javax.swing.ImageIcon;

/**
 * Parede desenhada no mapa e que bloqueia a passagem do jogador.
 *
 * @author David J. Barnes and Michael Kolling and Luiz Merschmann
 */
public class Parede {
    private final Posicao posicaoOrigem;
    private final Image imagem;

    /**
     * Cria uma parede na posição informada.
     *
     * @param posicao posição de origem da parede
     * @throws IllegalArgumentException se a posição for nula
     */
    public Parede(Posicao posicao) {
        if (posicao == null) {
            throw new IllegalArgumentException("A posicao da parede nao pode ser nula.");
        }
        this.posicaoOrigem = posicao;
        imagem = new ImageIcon(getClass().getResource("/Imagens/tijolo.png")).getImage();
    }

    /**
     * Retorna a posição de origem da parede.
     *
     * @return posição da parede no mapa
     */
    public Posicao getPosicaoOrigem() {
        return posicaoOrigem;
    }

    /**
     * Retorna a imagem usada para desenhar a parede.
     *
     * @return imagem da parede
     */
    public Image getImagem() {
        return imagem;
    }

}
