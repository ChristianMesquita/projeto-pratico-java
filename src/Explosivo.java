/** Representa a única carga explosiva carregada pelo jogador. */
public class Explosivo {
    private boolean utilizado;

    /** Cria uma carga explosiva que ainda não foi utilizada. */
    public Explosivo() {
    }

    /**
     * Verifica se a carga já foi utilizada.
     *
     * @return {@code true} se a carga já foi utilizada
     */
    public boolean foiUtilizado() {
        return utilizado;
    }

    /**
     * Usa a carga no ambiente atual e verifica se o tesouro está nele.
     *
     * @param ambienteAtual ambiente onde a carga será usada
     * @param tesouro tesouro que se deseja recuperar
     * @return {@code true} se o tesouro estiver no ambiente atual
     * @throws IllegalStateException se a carga já tiver sido usada
     * @throws IllegalArgumentException se o ambiente ou o tesouro forem nulos
     */
    public boolean usar(Ambiente ambienteAtual, Tesouro tesouro) {
        if (utilizado) {
            throw new IllegalStateException("A carga explosiva ja foi utilizada.");
        }
        if (ambienteAtual == null || tesouro == null) {
            throw new IllegalArgumentException("Ambiente e tesouro sao obrigatorios.");
        }
        utilizado = true;
        return tesouro.estaEm(ambienteAtual);
    }
}
