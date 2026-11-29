/**
 * Ponto de entrada da aplicação gráfica do jogo.
 *
 * @author Luiz Merschmann
 */
public class Principal {

    /** Cria o ponto de entrada da aplicação gráfica. */
    public Principal() {
    }

    /**
     * Inicia o controlador da interface gráfica.
     *
     * @param args argumentos de linha de comando, não utilizados
     */
    public static void main(String[] args) {
        new ControladorJogoGUI();
    }
}
