
/** Ponto de entrada da versão textual do jogo. */
public class Programa {

    /** Cria o ponto de entrada da versão textual. */
    public Programa() {
    }

    /**
     * Cria e executa uma partida no terminal.
     *
     * @param args argumentos de linha de comando, não utilizados
     */
    public static void main(String[] args) {
        Jogo jogo = new Jogo();

        jogo.jogar();
    }

}
