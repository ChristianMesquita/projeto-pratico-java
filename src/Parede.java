import java.awt.Image;
import javax.swing.ImageIcon;

public class Parede {
    private final Posicao posicaoOrigem;
    private final Image imagem;

    public Parede(Posicao posicao) {
        if (posicao == null) {
            throw new IllegalArgumentException("A posicao da parede nao pode ser nula.");
        }
        this.posicaoOrigem = posicao;
        imagem = new ImageIcon(getClass().getResource("/Imagens/tijolo.png")).getImage();
    }

    public Posicao getPosicaoOrigem() {
        return posicaoOrigem;
    }

    public Image getImagem(){
        return imagem;
    }

}
