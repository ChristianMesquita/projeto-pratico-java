public class Dica extends Item {
    private final String texto;

    public Dica(String texto) {
        if (texto == null || texto.isEmpty()) {
            throw new IllegalArgumentException("O texto da dica e obrigatorio.");
        }
        this.texto = texto;
    }

    @Override
    public String getMensagemEncontrado() {
        return "Voce encontrou uma dica: " + texto;
    }

    public String getTexto() {
        return texto;
    }
}
