import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/** Liga os comandos e as atualizações da janela à lógica da partida. */
public class ControladorJogoGUI {
    private final Jogo jogo;
    private final Simulacao simulacao;
    private int dicasExibidas;

    /** Cria o jogo, configura os eventos da janela e apresenta o estado inicial. */
    public ControladorJogoGUI() {
        jogo = new Jogo();
        simulacao = new Simulacao();
        dicasExibidas = 0;

        simulacao.definirAcaoComando(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                processarComando(evento.getActionCommand());
            }
        });
        simulacao.definirAcaoFimMovimento(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                simulacao.definirEntradaHabilitada(!jogo.terminou());
            }
        });

        simulacao.adicionarMensagem(jogo.iniciar());
        atualizarJanela();
    }

    private void processarComando(String texto) {
        String idAnterior = jogo.getAmbienteAtual().getId();
        String resposta = jogo.processarEntrada(texto);
        simulacao.adicionarMensagem(resposta);
        atualizarJanela();

        String idAtual = jogo.getAmbienteAtual().getId();
        if (!idAnterior.equals(idAtual)) {
            simulacao.moverParaAmbiente(idAtual);
        } else if (jogo.terminou()) {
            simulacao.definirEntradaHabilitada(false);
        }
    }

    private void atualizarJanela() {
        Ambiente ambiente = jogo.getAmbienteAtual();
        simulacao.atualizarInformacoes(
                jogo.getTentativasRestantes(),
                jogo.getDurabilidadeChaveExibida(),
                ambiente.getNome(),
                jogo.getNomesSaidasAtuais());

        List<Dica> dicas = jogo.getDicasEncontradas();
        while (dicasExibidas < dicas.size()) {
            Dica dica = dicas.get(dicasExibidas);
            simulacao.adicionarDicaEncontrada(dica.getTexto());
            dicasExibidas++;
        }
    }
}
