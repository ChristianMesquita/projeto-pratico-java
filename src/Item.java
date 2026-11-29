public abstract class Item {
    private boolean encontrado;

    public abstract String getMensagemEncontrado();

    public boolean foiEncontrado() {
        return encontrado;
    }

    public void marcarComoEncontrado() {
        encontrado = true;
    }
}
