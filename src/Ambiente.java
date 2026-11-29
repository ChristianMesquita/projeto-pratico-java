import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Representa um ambiente da casa e as portas que o conectam a outros ambientes.
 *
 * @author Michael Kölling and David J. Barnes (traduzido por Julio Cesar Alves)
 */
public class Ambiente {
    private final String id;
    private final String nome;
    private final String descricao;
    private final Map<String, Porta> saidas;
    private final List<Item> itens;

    /**
     * Cria um ambiente.
     *
     * @param id identificador usado pelos dados e pelo mapa
     * @param nome nome exibido ao jogador
     * @param descricao descrição usada nas mensagens do jogo
     * @throws IllegalArgumentException se algum argumento for nulo
     */
    public Ambiente(String id, String nome, String descricao) {
        if (id == null || nome == null || descricao == null) {
            throw new IllegalArgumentException("Id, nome e descricao sao obrigatorios.");
        }
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        saidas = new LinkedHashMap<String, Porta>();
        itens = new ArrayList<Item>();
    }

    /**
     * Retorna o identificador do ambiente.
     *
     * @return identificador usado pelos dados e pelo mapa
     */
    public String getId() {
        return id;
    }

    /**
     * Retorna o nome do ambiente.
     *
     * @return nome exibido ao jogador
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna a descrição do ambiente.
     *
     * @return descrição usada nas mensagens
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Retorna as chaves internas cadastradas para as portas deste ambiente.
     *
     * @return chaves das saídas separadas por espaços
     */
    public String getSaidas() {
        String saidasDisponiveis = "";
        for (String direcao : saidas.keySet()) {
            if (saidasDisponiveis.length() > 0) {
                saidasDisponiveis = saidasDisponiveis + " ";
            }
            saidasDisponiveis = saidasDisponiveis + direcao;
        }
        return saidasDisponiveis;
    }

    /**
     * Retorna os nomes dos ambientes alcançados pelas portas deste ambiente.
     *
     * @return nomes dos ambientes separados por vírgulas
     */
    public String getNomesSaidas() {
        String nomes = "";
        for (Porta porta : saidas.values()) {
            Ambiente outroAmbiente = porta.getOutroAmbiente(this);
            if (nomes.length() > 0) {
                nomes = nomes + ", ";
            }
            nomes = nomes + outroAmbiente.getNome();
        }
        return nomes;
    }

    /**
     * Procura uma porta pela chave cadastrada.
     *
     * @param direcao chave usada para identificar a porta
     * @return a porta correspondente ou {@code null} quando não existe
     */
    public Porta getPorta(String direcao) {
        return saidas.get(direcao);
    }

    /**
     * Procura o ambiente conectado por uma chave de saída.
     *
     * @param direcao chave usada para identificar a saída
     * @return ambiente conectado ou {@code null} quando não existe saída
     */
    public Ambiente getAmbiente(String direcao) {
        Porta porta = getPorta(direcao);
        if (porta == null) {
            return null;
        }
        return porta.getOutroAmbiente(this);
    }

    /**
     * Registra uma porta neste ambiente.
     *
     * @param direcao chave única usada para identificar a saída
     * @param porta porta que conecta este ambiente a outro
     * @throws IllegalArgumentException se a chave ou a porta forem inválidas
     */
    public void ajustarSaidas(String direcao, Porta porta) {
        if (direcao == null || direcao.length() == 0 || porta == null) {
            throw new IllegalArgumentException("Direcao e porta sao obrigatorias.");
        }

        for (int indice = 0; indice < direcao.length(); indice++) {
            if (Character.isWhitespace(direcao.charAt(indice))) {
                throw new IllegalArgumentException("A direcao nao pode conter espacos.");
            }
        }

        saidas.put(direcao, porta);
    }

    /**
     * Adiciona um item que pode ser encontrado neste ambiente.
     *
     * @param item item a ser adicionado
     * @throws IllegalArgumentException se o item for nulo
     */
    public void adicionarItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("O item nao pode ser nulo.");
        }
        itens.add(item);
    }

    /**
     * Retorna os itens do ambiente em uma lista que não pode ser alterada.
     *
     * @return itens cadastrados neste ambiente
     */
    public List<Item> getItens() {
        return Collections.unmodifiableList(itens);
    }
}
