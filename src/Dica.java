/** Item que revela uma informação sobre a localização do tesouro. */
public class Dica extends Item {
    private final String texto;

    /**
     * Cria uma dica com o texto informado.
     *
     * @param texto conteúdo da dica
     * @throws IllegalArgumentException se o texto for nulo ou vazio
     */
    public Dica(String texto) {
        if (texto == null || texto.isEmpty()) {
            throw new IllegalArgumentException("O texto da dica e obrigatorio.");
        }
        this.texto = texto;
    }

    /**
     * Retorna a mensagem exibida quando o jogador encontra a dica.
     *
     * @return mensagem de descoberta da dica
     */
    @Override
    public String getMensagemEncontrado() {
        return "Voce encontrou uma dica: " + texto;
    }

    /**
     * Retorna o conteúdo da dica.
     *
     * @return texto da dica
     */
    public String getTexto() {
        return texto;
    }
}
