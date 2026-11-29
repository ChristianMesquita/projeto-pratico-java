import java.util.Random;

/**
 * Representa uma localização no mapa
 * 
 * @author David J. Barnes and Michael Kolling and Luiz Merschmann
 */
public class Posicao {
    private final int x;
    private final int y;
    private static final Random rand = new Random();

    /**
     * Representa uma localização na cidade
     * 
     * @param x Coordenada x: deve ser maior ou igual a 0.
     * @param y Coordenada y: deve ser maior ou igual a 0.
     */
    public Posicao(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Retorna a coordenada horizontal.
     *
     * @return coordenada x
     */
    public int getX() {
        return x;
    }

    /**
     * Retorna a coordenada vertical.
     *
     * @return coordenada y
     */
    public int getY() {
        return y;
    }

    /**
     * Calcula uma posição vizinha que aproxima esta posição do destino.
     * 
     * @param localizacaoDestino posição que se deseja alcançar
     * @return próxima posição a percorrer
     */
    public Posicao proximaLocalizacao(Posicao localizacaoDestino) {
        if (localizacaoDestino.equals(this)) {// Verifica se já alcancou o destino
            return localizacaoDestino;
        } else {
            int destX = localizacaoDestino.getX();
            int destY = localizacaoDestino.getY();
            int deslocX = x < destX ? 1 : x > destX ? -1 : 0;// Deslocamento de 1 ou 0 ou -1 posição em x
            int deslocY = y < destY ? 1 : y > destY ? -1 : 0;// Deslocamento de 1 ou 0 ou -1 posição em y
            Posicao novaLocalizacao;
            if (deslocX != 0 && deslocY != 0) {// Se nenhuma coordenada coincide com a localizacao destino
                if (rand.nextInt(2) == 0) {// Atualizar x
                    novaLocalizacao = new Posicao(x + deslocX, y);
                } else {// Atualizar y
                    novaLocalizacao = new Posicao(x, y + deslocY);
                }
            } else {
                if (deslocX != 0)
                    novaLocalizacao = new Posicao(x + deslocX, y);
                else
                    novaLocalizacao = new Posicao(x, y + deslocY);
            }
            return novaLocalizacao;
        }
    }

    /**
     * Verifica igualdade de coordenadas com outro objeto.
     * 
     * @param obj objeto comparado
     * @return {@code true} se o objeto for uma posição com as mesmas coordenadas
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        } else if (!(obj instanceof Posicao)) {
            return false;
        } else {
            Posicao outro = (Posicao) obj;
            return x == outro.x && y == outro.y;
        }
    }

    /**
     * Calcula um código hash consistente com a igualdade das coordenadas.
     *
     * @return código hash desta posição
     */
    @Override
    public int hashCode() {
        int resultado = 17;
        resultado = 31 * resultado + x;
        resultado = 31 * resultado + y;
        return resultado;
    }

    /**
     * Retorna as coordenadas no formato {@code (x, y)}.
     *
     * @return representação textual da posição
     */
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

}
