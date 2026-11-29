import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Ambiente {
    private final String id;
    private final String nome;
    private final String descricao;
    private final Map<String, Porta> saidas;
    private final List<Item> itens;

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

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getSaidas() {
        StringBuilder saidasDisponiveis = new StringBuilder();
        for (String direcao : saidas.keySet()) {
            if (saidasDisponiveis.length() > 0) {
                saidasDisponiveis.append(" ");
            }
            saidasDisponiveis.append(direcao);
        }
        return saidasDisponiveis.toString();
    }

    public String getNomesSaidas() {
        StringBuilder nomes = new StringBuilder();
        for (Porta porta : saidas.values()) {
            Ambiente outroAmbiente = porta.getOutroAmbiente(this);
            if (nomes.length() > 0) {
                nomes.append(", ");
            }
            nomes.append(outroAmbiente.getNome());
        }
        return nomes.toString();
    }

    public Porta getPorta(String direcao) {
        return saidas.get(direcao);
    }

    public Ambiente getAmbiente(String direcao) {
        Porta porta = getPorta(direcao);
        if (porta == null) {
            return null;
        }
        return porta.getOutroAmbiente(this);
    }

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

    public void adicionarItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("O item nao pode ser nulo.");
        }
        itens.add(item);
    }

    public List<Item> getItens() {
        return Collections.unmodifiableList(itens);
    }
}
