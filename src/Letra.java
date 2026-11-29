import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;

/** Letra desenhada em uma posição do mapa. */
public class Letra {
    private final Posicao posicaoOrigem;
    private final Image imagem;

    /**
     * Cria a imagem da letra na posição indicada.
     *
     * @param posicao posição de origem da letra
     * @param letra caractere a desenhar
     * @throws IllegalArgumentException se a posição for nula
     */
    public Letra(Posicao posicao, char letra) {
        if (posicao == null) {
            throw new IllegalArgumentException("A posicao da letra nao pode ser nula.");
        }
        this.posicaoOrigem = posicao;
        imagem = charParaImagem(letra);
    }

    /**
     * Retorna a posição de origem da letra.
     *
     * @return posição da letra no mapa
     */
    public Posicao getPosicaoOrigem() {
        return posicaoOrigem;
    }

    /**
     * Retorna a imagem usada para desenhar a letra.
     *
     * @return imagem do caractere
     */
    public Image getImagem() {
        return imagem;
    }

    private Image charParaImagem(char c) {
        int largura = 40;
        int altura = 40;

        BufferedImage imagem = new BufferedImage(
            largura,
            altura,
            BufferedImage.TYPE_INT_ARGB
        );

        Graphics2D g = imagem.createGraphics();

        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.setColor(Color.BLACK);

        g.drawString(String.valueOf(c), 5, 30);

        g.dispose();

        return imagem;
    }
    
}
