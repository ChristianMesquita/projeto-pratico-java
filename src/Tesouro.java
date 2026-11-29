/** Tesouro que deve ser encontrado em um dos ambientes da casa. */
public class Tesouro {
    private final Ambiente ambiente;

    /**
     * Posiciona o tesouro no ambiente informado.
     *
     * @param ambiente ambiente que contém o tesouro
     * @throws IllegalArgumentException se o ambiente for nulo
     */
    public Tesouro(Ambiente ambiente) {
        if (ambiente == null) {
            throw new IllegalArgumentException("O ambiente do tesouro e obrigatorio.");
        }
        this.ambiente = ambiente;
    }

    /**
     * Retorna o ambiente que contém o tesouro.
     *
     * @return ambiente do tesouro
     */
    public Ambiente getAmbiente() {
        return ambiente;
    }

    /**
     * Verifica se o tesouro está no ambiente informado.
     *
     * @param ambienteAtual ambiente a verificar
     * @return {@code true} se for o ambiente do tesouro
     */
    public boolean estaEm(Ambiente ambienteAtual) {
        return ambiente == ambienteAtual;
    }
}
