public class Tesouro {
    private final Ambiente ambiente;

    public Tesouro(Ambiente ambiente) {
        if (ambiente == null) {
            throw new IllegalArgumentException("O ambiente do tesouro e obrigatorio.");
        }
        this.ambiente = ambiente;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public boolean estaEm(Ambiente ambienteAtual) {
        return ambiente == ambienteAtual;
    }
}
