public class Porta {
    private final Ambiente primeiroAmbiente;
    private final Ambiente segundoAmbiente;
    private boolean funcionando;

    public Porta(Ambiente primeiroAmbiente, Ambiente segundoAmbiente) {
        if (primeiroAmbiente == null || segundoAmbiente == null
                || primeiroAmbiente == segundoAmbiente) {
            throw new IllegalArgumentException("A porta deve conectar dois ambientes diferentes.");
        }
        this.primeiroAmbiente = primeiroAmbiente;
        this.segundoAmbiente = segundoAmbiente;
    }

    public Ambiente getOutroAmbiente(Ambiente ambiente) {
        if (ambiente == primeiroAmbiente) {
            return segundoAmbiente;
        }
        if (ambiente == segundoAmbiente) {
            return primeiroAmbiente;
        }
        return null;
    }

    public boolean estaFuncionando() {
        return funcionando;
    }

    public void definirEstado(boolean funcionando) {
        this.funcionando = funcionando;
    }
}
