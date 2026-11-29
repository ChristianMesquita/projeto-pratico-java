/** Porta que conecta dois ambientes e pode estar emperrada ou funcionando. */
public class Porta {
    private final Ambiente primeiroAmbiente;
    private final Ambiente segundoAmbiente;
    private boolean funcionando;

    /**
     * Cria uma porta entre dois ambientes distintos.
     *
     * @param primeiroAmbiente primeiro ambiente conectado
     * @param segundoAmbiente segundo ambiente conectado
     * @throws IllegalArgumentException se algum ambiente for nulo ou ambos forem iguais
     */
    public Porta(Ambiente primeiroAmbiente, Ambiente segundoAmbiente) {
        if (primeiroAmbiente == null || segundoAmbiente == null
                || primeiroAmbiente == segundoAmbiente) {
            throw new IllegalArgumentException("A porta deve conectar dois ambientes diferentes.");
        }
        this.primeiroAmbiente = primeiroAmbiente;
        this.segundoAmbiente = segundoAmbiente;
    }

    /**
     * Obtém o ambiente ligado à porta que não corresponde ao argumento.
     *
     * @param ambiente um dos ambientes conectados
     * @return o outro ambiente, ou {@code null} se o argumento não participar da porta
     */
    public Ambiente getOutroAmbiente(Ambiente ambiente) {
        if (ambiente == primeiroAmbiente) {
            return segundoAmbiente;
        }
        if (ambiente == segundoAmbiente) {
            return primeiroAmbiente;
        }
        return null;
    }

    /**
     * Verifica se a porta está funcionando.
     *
     * @return {@code true} se a porta pode ser aberta normalmente
     */
    public boolean estaFuncionando() {
        return funcionando;
    }

    /**
     * Define o estado atual da porta.
     *
     * @param funcionando {@code true} para uma porta funcionando
     */
    public void definirEstado(boolean funcionando) {
        this.funcionando = funcionando;
    }
}
