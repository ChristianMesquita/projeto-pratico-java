import java.io.File;
import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

/**
 * Representa um mapa com todos os itens que participam da simulacao
 * 
 * @author David J. Barnes and Michael Kolling and Luiz Merschmann
 */
public class Mapa {
    private final Jogador[][] jogador;
    private final Parede[][] parede;
    private final Letra[][] letreiro;
    private final int largura;
    private final int altura;

    private static final int LARGURA_PADRAO = 20;
    private static final int ALTURA_PADRAO = 17;

    /**
     * Cria mapa para alocar itens da simulacao.
     * 
     * @param largura: largura da área de simulacao.
     * @param altura:  altura da área de simulação.
     */
    public Mapa(int largura, int altura) {
        if (largura < LARGURA_PADRAO || altura < ALTURA_PADRAO) {
            throw new IllegalArgumentException(
                    "O mapa deve ter ao menos " + LARGURA_PADRAO + " colunas e "
                            + ALTURA_PADRAO + " linhas para acomodar o leiaute.");
        }
        this.largura = largura;
        this.altura = altura;
        jogador = new Jogador[largura][altura];
        parede = new Parede[largura][altura];
        letreiro = new Letra[largura][altura];
        carregarMapa();
    }

    private void carregarMapa() {
        File arquivo = new File("dadosDoJogo.txt");
        if (!arquivo.isFile()) {
            arquivo = new File("src/dadosDoJogo.txt");
        }
        if (!arquivo.isFile()) {
            throw new IllegalStateException("Nao foi encontrado o arquivo dadosDoJogo.txt.");
        }

        boolean dimensoesEncontradas = false;
        int paredesCarregadas = 0;
        int letrasCarregadas = 0;
        try (Scanner leitor = new Scanner(arquivo, StandardCharsets.UTF_8.name())) {
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                if (linha.isEmpty()) {
                    continue;
                }
                String[] campos = linha.split("\\|", -1);
                if (campos[0].equals("MAPA")) {
                    if (campos.length != 3 || dimensoesEncontradas) {
                        throw new IllegalStateException("Registro MAPA invalido: " + linha);
                    }
                    int larguraConfigurada = Integer.parseInt(campos[1]);
                    int alturaConfigurada = Integer.parseInt(campos[2]);
                    if (larguraConfigurada > largura || alturaConfigurada > altura) {
                        throw new IllegalStateException("O mapa configurado nao cabe na area criada.");
                    }
                    dimensoesEncontradas = true;
                } else if (campos[0].equals("PAREDE")) {
                    if (campos.length != 3) {
                        throw new IllegalStateException("Registro PAREDE invalido: " + linha);
                    }
                    int x = Integer.parseInt(campos[1]);
                    int y = Integer.parseInt(campos[2]);
                    if (!estaDentro(x, y) || parede[x][y] != null) {
                        throw new IllegalStateException("Posicao de parede invalida: " + linha);
                    }
                    parede[x][y] = new Parede(new Posicao(x, y));
                    paredesCarregadas++;
                } else if (campos[0].equals("LETRA")) {
                    if (campos.length != 4 || campos[3].length() != 1) {
                        throw new IllegalStateException("Registro LETRA invalido: " + linha);
                    }
                    int x = Integer.parseInt(campos[1]);
                    int y = Integer.parseInt(campos[2]);
                    if (!estaDentro(x, y) || letreiro[x][y] != null) {
                        throw new IllegalStateException("Posicao de letreiro invalida: " + linha);
                    }
                    letreiro[x][y] = new Letra(new Posicao(x, y), campos[3].charAt(0));
                    letrasCarregadas++;
                }
            }
        } catch (FileNotFoundException excecao) {
            throw new IllegalStateException("Nao foi possivel ler dadosDoJogo.txt.", excecao);
        } catch (NumberFormatException excecao) {
            throw new IllegalStateException("Ha uma coordenada invalida em dadosDoJogo.txt.", excecao);
        }

        if (!dimensoesEncontradas || paredesCarregadas == 0 || letrasCarregadas == 0) {
            throw new IllegalStateException("Os dados graficos do mapa estao incompletos.");
        }
    }
    /**
     * Cria mapa com tamanho padrao.
     */
    public Mapa() {
        this(LARGURA_PADRAO, ALTURA_PADRAO);
    }

    public void adicionarItem(Jogador j) {
        if (j == null || j.getPosicaoOrigem() == null) {
            throw new IllegalArgumentException("O jogador deve ter uma posicao definida.");
        }
        int x = j.getPosicaoOrigem().getX();
        int y = j.getPosicaoOrigem().getY();
        if (!estaDentro(x, y)) {
            throw new IllegalArgumentException("A posicao do jogador esta fora do mapa.");
        }
        if (!podePassar(x, y)) {
            throw new IllegalArgumentException("O jogador nao pode ser colocado em uma parede.");
        }
        jogador[x][y] = j;
    }

    public void removerItem(Jogador j) {
        if (j == null || j.getPosicaoOrigem() == null) {
            return;
        }
        int x = j.getPosicaoOrigem().getX();
        int y = j.getPosicaoOrigem().getY();
        if (estaDentro(x, y) && jogador[x][y] == j) {
            jogador[x][y] = null;
        }
    }

    public void atualizarMapa(Jogador j) {
        if (j == null || j.getPosicaoOrigem() == null) {
            throw new IllegalArgumentException("O jogador deve ter uma posicao definida.");
        }
        int novaX = j.getPosicaoOrigem().getX();
        int novaY = j.getPosicaoOrigem().getY();
        if (!estaDentro(novaX, novaY)) {
            throw new IllegalArgumentException("A posicao do jogador esta fora do mapa.");
        }
        if (!podePassar(novaX, novaY)) {
            throw new IllegalArgumentException("O jogador nao pode ser colocado em uma parede.");
        }
        for (int x = 0; x < largura; x++) {
            for (int y = 0; y < altura; y++) {
                if (jogador[x][y] == j) {
                    jogador[x][y] = null;
                }
            }
        }
        jogador[novaX][novaY] = j;
    }

    public Jogador getJogador(int x, int y) {
        return jogador[x][y];
    }

    public Parede getParede(int x, int y) {
        return parede[x][y];
    }

    public Letra getLetra(int x, int y) {
        return letreiro[x][y];
    }

    public int getLargura() {
        return largura;
    }

    public int getAltura() {
        return altura;
    }

    public boolean podePassar(int x, int y) {
        return estaDentro(x, y) && !temParede(x, y);
    }

    private boolean temParede(int x, int y) {
        return parede[x][y] != null;
    }

    public boolean estaDentro(int x, int y) {
        return x >= 0 && x < largura
                && y >= 0 && y < altura;
    }

    public List<Posicao> encontrarCaminho(
            Posicao origem,
            Posicao destino) {

        HeuristicaAEstrela heuristica = new HeuristicaAEstrela(this);

        return heuristica.encontrarCaminho(
                origem,
                destino);
    }

}
