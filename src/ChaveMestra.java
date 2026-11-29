/** Item que permite abrir portas sem consumir tentativas do jogador. */
public class ChaveMestra extends Item {
    private int durabilidade;

    /**
     * Cria a chave mestra com a durabilidade informada.
     *
     * @param durabilidade quantidade de portas que a chave pode abrir
     * @throws IllegalArgumentException se a durabilidade não estiver entre 1 e 10
     */
    public ChaveMestra(int durabilidade) {
        if (durabilidade < 1 || durabilidade > 10) {
            throw new IllegalArgumentException("A durabilidade deve estar entre 1 e 10.");
        }
        this.durabilidade = durabilidade;
    }

    /**
     * Retorna a mensagem exibida quando o jogador encontra a chave.
     *
     * @return mensagem de descoberta da chave
     */
    @Override
    public String getMensagemEncontrado() {
        return "Voce encontrou a chave mestra. Durabilidade: " + durabilidade + " portas.";
    }

    /**
     * Retorna a durabilidade restante da chave.
     *
     * @return quantidade de portas que ainda podem ser abertas
     */
    public int getDurabilidade() {
        return durabilidade;
    }

    /**
     * Verifica se a chave ainda pode ser usada.
     *
     * @return {@code true} se ainda houver durabilidade
     */
    public boolean podeAbrirPorta() {
        return durabilidade > 0;
    }

    /**
     * Consome uma unidade de durabilidade.
     *
     * @throws IllegalStateException se a chave não puder mais abrir portas
     */
    public void usar() {
        if (!podeAbrirPorta()) {
            throw new IllegalStateException("A chave mestra nao tem mais durabilidade.");
        }
        durabilidade--;
    }
}
