public class Explosivo {
    private boolean utilizado;

    public boolean foiUtilizado() {
        return utilizado;
    }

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
