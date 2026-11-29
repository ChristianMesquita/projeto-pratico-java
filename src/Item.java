/** Classe base para itens que podem ser encontrados em um ambiente. */
public abstract class Item {
    private boolean encontrado;

    /** Cria um item ainda não encontrado. */
    public Item() {
    }

    /**
     * Retorna a mensagem que a implementação do item apresenta ao encontrá-lo.
     *
     * @return mensagem de descoberta
     */
    public abstract String getMensagemEncontrado();

    /**
     * Verifica se o item já foi encontrado.
     *
     * @return {@code true} se o item já foi encontrado
     */
    public boolean foiEncontrado() {
        return encontrado;
    }

    /** Marca o item como encontrado pelo jogador. */
    public void marcarComoEncontrado() {
        encontrado = true;
    }
}
