public class ChaveMestra extends Item {
    private int durabilidade;

    public ChaveMestra(int durabilidade) {
        if (durabilidade < 1 || durabilidade > 10) {
            throw new IllegalArgumentException("A durabilidade deve estar entre 1 e 10.");
        }
        this.durabilidade = durabilidade;
    }

    @Override
    public String getMensagemEncontrado() {
        return "Voce encontrou a chave mestra. Durabilidade: " + durabilidade + " portas.";
    }

    public int getDurabilidade() {
        return durabilidade;
    }

    public boolean podeAbrirPorta() {
        return durabilidade > 0;
    }

    public void usar() {
        if (!podeAbrirPorta()) {
            throw new IllegalStateException("A chave mestra nao tem mais durabilidade.");
        }
        durabilidade--;
    }
}
