import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

/**
 * Controla uma partida, seus ambientes, itens, comandos e condições de término.
 *
 * @author Michael Kölling and David J. Barnes (traduzido por Julio Cesar Alves)
 */
public class Jogo {
    private final Analisador analisador;
    private final List<Ambiente> ambientes;
    private final List<Porta> portas;
    private final Random aleatorio;
    private final Tesouro tesouro;
    private final ChaveMestra chaveMestra;
    private final Explosivo explosivo;
    private final Ambiente ambienteDicaUm;
    private final Ambiente ambienteDicaDois;
    private final Ambiente ambienteChave;
    private final Dica dicaUm;
    private final Dica dicaDois;
    private final List<Dica> dicasEncontradas;
    private String mensagens;
    private Ambiente ambienteAtual;
    private int tentativasRestantes;
    private boolean chaveEncontrada;
    private boolean terminou;
    private boolean venceu;
    private boolean iniciado;

    /** Carrega os dados da casa e prepara uma nova partida. */
    public Jogo() {
        DadosAmbientes dados = carregarAmbientes();
        ambientes = dados.ambientes;
        portas = dados.portas;
        ambienteAtual = dados.inicio;
        aleatorio = new Random();
        tentativasRestantes = aleatorio.nextInt(21) + 10;

        Ambiente ambienteTesouro = escolherAmbiente();
        tesouro = new Tesouro(ambienteTesouro);
        chaveMestra = new ChaveMestra(aleatorio.nextInt(10) + 1);
        explosivo = new Explosivo();

        Ambiente ambienteFalsoUm = escolherAmbienteDiferente(ambienteTesouro, null);
        Ambiente ambienteFalsoDois = escolherAmbienteDiferente(ambienteTesouro, ambienteFalsoUm);
        dicaUm = new Dica("O tesouro nao esta no(a) " + ambienteFalsoUm.getNome() + ".");
        dicaDois = new Dica("O tesouro nao esta no(a) " + ambienteFalsoDois.getNome() + ".");

        ambienteDicaUm = escolherAmbiente();
        ambienteDicaDois = escolherAmbiente();
        ambienteChave = escolherAmbiente();
        ambienteDicaUm.adicionarItem(dicaUm);
        ambienteDicaDois.adicionarItem(dicaDois);
        ambienteChave.adicionarItem(chaveMestra);

        chaveEncontrada = false;
        terminou = false;
        venceu = false;
        iniciado = false;
        dicasEncontradas = new ArrayList<Dica>();
        mensagens = "";
        redefinirEstadoPortas();
        salvarGabarito();
        analisador = new Analisador();
    }

    /** Executa a versão textual da partida até que ela termine. */
    public void jogar() {
        System.out.print(iniciar());

        while (!terminou) {
            Comando comando = analisador.pegarComando();
            processarComando(comando);
            System.out.print(consumirMensagens());
        }

        if (venceu) {
            adicionarMensagem("Parabens! Voce recuperou o tesouro e venceu o jogo.");
        } else {
            adicionarMensagem("Obrigado por jogar. Ate mais!");
        }
        System.out.print(consumirMensagens());
    }

    /**
     * Inicia a partida e retorna as mensagens de boas-vindas e do ambiente inicial.
     * Chamadas seguintes não reiniciam o estado do jogo.
     *
     * @return mensagens produzidas durante a inicialização
     */
    public String iniciar() {
        if (!iniciado) {
            iniciado = true;
            imprimirBoasVindas();
            processarItensDoAmbiente();
        }
        return consumirMensagens();
    }

    /**
     * Interpreta e executa um comando digitado na interface gráfica.
     *
     * @param texto linha de comando, incluindo argumentos com espaços
     * @return mensagens produzidas pelo comando
     */
    public String processarEntrada(String texto) {
        if (!iniciado) {
            iniciar();
        }
        String entrada = texto == null ? "" : texto;
        int inicio = 0;
        while (inicio < entrada.length() && Character.isWhitespace(entrada.charAt(inicio))) {
            inicio++;
        }
        int fimComando = inicio;
        while (fimComando < entrada.length() && !Character.isWhitespace(entrada.charAt(fimComando))) {
            fimComando++;
        }
        String primeiraPalavra = null;
        String segundaPalavra = null;
        if (fimComando > inicio) {
            primeiraPalavra = entrada.substring(inicio, fimComando);
            int inicioArgumento = fimComando;
            while (inicioArgumento < entrada.length()
                    && Character.isWhitespace(entrada.charAt(inicioArgumento))) {
                inicioArgumento++;
            }
            if (inicioArgumento < entrada.length()) {
                segundaPalavra = entrada.substring(inicioArgumento);
            }
        }

        PalavrasComando palavras = new PalavrasComando();
        Comando comando;
        if (palavras.ehComando(primeiraPalavra)) {
            comando = new Comando(primeiraPalavra, segundaPalavra);
        } else {
            comando = new Comando(null, segundaPalavra);
        }
        processarComando(comando);

        if (terminou) {
            if (venceu) {
                adicionarMensagem("Parabens! Voce recuperou o tesouro e venceu o jogo.");
            } else {
                adicionarMensagem("Obrigado por jogar. Ate mais!");
            }
        }
        return consumirMensagens();
    }

    /**
     * Retorna o número de tentativas de abertura de portas ainda disponível.
     *
     * @return tentativas restantes
     */
    public int getTentativasRestantes() {
        return tentativasRestantes;
    }

    /**
     * Retorna a durabilidade da chave quando encontrada.
     *
     * @return durabilidade restante ou {@code -1} antes de encontrar a chave
     */
    public int getDurabilidadeChaveExibida() {
        if (!chaveEncontrada) {
            return -1;
        }
        return chaveMestra.getDurabilidade();
    }

    /**
     * Retorna o ambiente em que o jogador se encontra.
     *
     * @return ambiente atual
     */
    public Ambiente getAmbienteAtual() {
        return ambienteAtual;
    }

    /**
     * Retorna os nomes dos ambientes acessíveis a partir da posição atual.
     *
     * @return nomes das saídas atuais
     */
    public String getNomesSaidasAtuais() {
        return ambienteAtual.getNomesSaidas();
    }

    /**
     * Retorna as dicas encontradas em uma lista somente para leitura.
     *
     * @return dicas encontradas
     */
    public List<Dica> getDicasEncontradas() {
        return Collections.unmodifiableList(dicasEncontradas);
    }

    /**
     * Verifica se a partida terminou.
     *
     * @return {@code true} se a partida terminou
     */
    public boolean terminou() {
        return terminou;
    }

    /**
     * Verifica se o jogador venceu a partida.
     *
     * @return {@code true} se o tesouro foi recuperado
     */
    public boolean venceu() {
        return venceu;
    }

    private void adicionarMensagem(String mensagem) {
        mensagens = mensagens + mensagem + "\n";
    }

    private String consumirMensagens() {
        String resultado = mensagens;
        mensagens = "";
        return resultado;
    }

    private void imprimirBoasVindas() {
        adicionarMensagem("");
        adicionarMensagem("Bem-vindo a Casa Assombrada!");
        adicionarMensagem("Encontre o tesouro enterrado antes que suas tentativas acabem.");
        adicionarMensagem("Voce tem uma carga explosiva. Use 'cavar' no ambiente escolhido.");
        adicionarMensagem("Digite 'ajuda' se voce precisar de ajuda.");
        adicionarMensagem("Tentativas de abertura restantes: " + tentativasRestantes);
        imprimirLocalizacaoAtual();
    }

    private void imprimirLocalizacaoAtual() {
        adicionarMensagem("Voce esta " + ambienteAtual.getDescricao());
        adicionarMensagem("Saidas: " + ambienteAtual.getNomesSaidas());
    }

    private void imprimirAjuda() {
        adicionarMensagem("Explore a casa para encontrar as duas dicas e a chave mestra.");
        adicionarMensagem("Comandos disponiveis:");
        adicionarMensagem("ir <nome do ambiente> - tenta abrir a porta normalmente");
        adicionarMensagem("chave <nome do ambiente> - usa a chave mestra para abrir a porta");
        adicionarMensagem("cavar - usa a carga explosiva no ambiente atual");
        adicionarMensagem("ajuda - mostra esta ajuda");
        adicionarMensagem("sair - encerra o jogo");
    }

    private void processarComando(Comando comando) {
        if (comando.ehDesconhecido()) {
            adicionarMensagem("Comando desconhecido. Digite 'ajuda' para ver as opcoes.");
            return;
        }

        String palavra = comando.getPalavraDeComando();
        if (palavra.equals("ajuda")) {
            imprimirAjuda();
        } else if (palavra.equals("ir")) {
            tentarAbrirPorta(comando, false);
        } else if (palavra.equals("chave")) {
            tentarAbrirPorta(comando, true);
        } else if (palavra.equals("cavar")) {
            if (comando.temSegundaPalavra()) {
                adicionarMensagem("Cavar o que?");
            } else {
                cavar();
            }
        } else if (palavra.equals("sair")) {
            if (comando.temSegundaPalavra()) {
                adicionarMensagem("Sair o que?");
            } else {
                terminou = true;
            }
        }
    }

    private void tentarAbrirPorta(Comando comando, boolean usarChave) {
        if (!comando.temSegundaPalavra()) {
            adicionarMensagem("Informe o nome do ambiente de destino.");
            return;
        }

        String destino = comando.getSegundaPalavra();
        Porta porta = ambienteAtual.getPorta(destino);
        if (porta == null) {
            Scanner leitor = new Scanner(ambienteAtual.getSaidas());
            while (leitor.hasNext() && porta == null) {
                String direcao = leitor.next();
                Porta portaPossivel = ambienteAtual.getPorta(direcao);
                Ambiente ambienteDestino = portaPossivel.getOutroAmbiente(ambienteAtual);
                if (ambienteDestino.getNome().equalsIgnoreCase(destino)) {
                    porta = portaPossivel;
                }
            }
            leitor.close();
        }
        if (porta == null) {
            adicionarMensagem("Esse ambiente nao possui uma porta nesta sala.");
            return;
        }

        if (usarChave) {
            abrirComChave(porta);
        } else {
            abrirNormalmente(porta);
        }
    }

    private void abrirNormalmente(Porta porta) {
        boolean abriu = porta.estaFuncionando();
        tentativasRestantes--;

        if (abriu) {
            ambienteAtual = porta.getOutroAmbiente(ambienteAtual);
            adicionarMensagem("A porta abriu.");
            imprimirLocalizacaoAtual();
            processarItensDoAmbiente();
        } else {
            adicionarMensagem("A porta esta emperrada. Voce nao conseguiu passar.");
        }

        redefinirEstadoPortas();
        adicionarMensagem("Tentativas de abertura restantes: " + tentativasRestantes);
        if (tentativasRestantes == 0) {
            terminou = true;
            adicionarMensagem("Suas tentativas acabaram. Voce perdeu o jogo.");
        }
    }

    private void abrirComChave(Porta porta) {
        if (!chaveEncontrada) {
            adicionarMensagem("Voce ainda nao encontrou a chave mestra.");
            return;
        }
        if (!chaveMestra.podeAbrirPorta()) {
            adicionarMensagem("A chave mestra perdeu toda a durabilidade.");
            return;
        }

        chaveMestra.usar();
        ambienteAtual = porta.getOutroAmbiente(ambienteAtual);
        redefinirEstadoPortas();
        adicionarMensagem("A chave mestra abriu a porta.");
        adicionarMensagem("Durabilidade restante da chave: " + chaveMestra.getDurabilidade());
        imprimirLocalizacaoAtual();
        processarItensDoAmbiente();
        adicionarMensagem("Tentativas de abertura restantes: " + tentativasRestantes);
    }

    private void processarItensDoAmbiente() {
        for (Item item : ambienteAtual.getItens()) {
            if (!item.foiEncontrado()) {
                adicionarMensagem(item.getMensagemEncontrado());
                item.marcarComoEncontrado();
                if (item == chaveMestra) {
                    chaveEncontrada = true;
                }
                if (item instanceof Dica) {
                    dicasEncontradas.add((Dica) item);
                }
            }
        }
    }

    private void cavar() {
        if (explosivo.foiUtilizado()) {
            adicionarMensagem("Voce ja usou sua carga explosiva.");
            return;
        }

        if (explosivo.usar(ambienteAtual, tesouro)) {
            venceu = true;
            terminou = true;
        } else {
            adicionarMensagem("Voce cavou no lugar errado. A carga acabou e voce perdeu o jogo.");
            terminou = true;
        }
    }

    private void redefinirEstadoPortas() {
        for (Porta porta : portas) {
            porta.definirEstado(aleatorio.nextBoolean());
        }
    }

    private Ambiente escolherAmbiente() {
        return ambientes.get(aleatorio.nextInt(ambientes.size()));
    }

    private Ambiente escolherAmbienteDiferente(Ambiente primeiro, Ambiente segundo) {
        List<Ambiente> opcoes = new ArrayList<Ambiente>();
        for (Ambiente ambiente : ambientes) {
            if (ambiente != primeiro && ambiente != segundo) {
                opcoes.add(ambiente);
            }
        }
        if (opcoes.isEmpty()) {
            throw new IllegalStateException("Sao necessarios pelo menos tres ambientes.");
        }
        return opcoes.get(aleatorio.nextInt(opcoes.size()));
    }

    private void salvarGabarito() {
        try {
            new Gabarito().salvar(tesouro, ambienteDicaUm, dicaUm,
                    ambienteDicaDois, dicaDois, ambienteChave, chaveMestra,
                    tentativasRestantes);
        } catch (IOException excecao) {
            throw new IllegalStateException("Nao foi possivel gravar o arquivo gabarito.txt.", excecao);
        }
    }

    private DadosAmbientes carregarAmbientes() {
        File arquivo = new File("dadosDoJogo.txt");
        if (!arquivo.isFile()) {
            arquivo = new File("src/dadosDoJogo.txt");
        }
        if (!arquivo.isFile()) {
            throw new IllegalStateException("Nao foi encontrado o arquivo dadosDoJogo.txt.");
        }

        List<String> registros = new ArrayList<String>();
        try (Scanner leitor = new Scanner(arquivo, "UTF-8")) {
            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                if (!linha.isEmpty()) {
                    registros.add(linha);
                }
            }
        } catch (FileNotFoundException excecao) {
            throw new IllegalStateException("Nao foi possivel ler dadosDoJogo.txt.", excecao);
        }

        Map<String, Ambiente> ambientesPorId = new HashMap<String, Ambiente>();
        for (String registro : registros) {
            String[] campos = registro.split("\\|", -1);
            if (campos[0].equals("AMBIENTE")) {
                if (campos.length != 4 || ambientesPorId.containsKey(campos[1])) {
                    throw new IllegalStateException("Registro AMBIENTE invalido: " + registro);
                }
                ambientesPorId.put(campos[1], new Ambiente(campos[1], campos[2], campos[3]));
            }
        }

        List<Porta> portasCarregadas = new ArrayList<Porta>();
        Ambiente inicio = null;
        for (String registro : registros) {
            String[] campos = registro.split("\\|", -1);
            if (campos[0].equals("INICIO")) {
                if (campos.length != 2 || inicio != null) {
                    throw new IllegalStateException("Registro INICIO invalido: " + registro);
                }
                inicio = ambientesPorId.get(campos[1]);
                if (inicio == null) {
                    throw new IllegalStateException("O ambiente inicial nao foi definido.");
                }
            } else if (campos[0].equals("PORTA")) {
                if (campos.length != 5) {
                    throw new IllegalStateException("Registro PORTA invalido: " + registro);
                }
                Ambiente primeiro = ambientesPorId.get(campos[1]);
                Ambiente segundo = ambientesPorId.get(campos[3]);
                if (primeiro == null || segundo == null
                        || primeiro.getPorta(campos[2]) != null
                        || segundo.getPorta(campos[4]) != null) {
                    throw new IllegalStateException("Conexao de porta invalida: " + registro);
                }
                Porta porta = new Porta(primeiro, segundo);
                primeiro.ajustarSaidas(campos[2], porta);
                segundo.ajustarSaidas(campos[4], porta);
                portasCarregadas.add(porta);
            } else if (!campos[0].equals("AMBIENTE")
                    && !campos[0].equals("MAPA")
                    && !campos[0].equals("PAREDE")
                    && !campos[0].equals("LETRA")
                    && !campos[0].equals("POSICAO_AMBIENTE")) {
                throw new IllegalStateException("Tipo de registro desconhecido: " + registro);
            }
        }

        if (inicio == null || ambientesPorId.size() < 3 || portasCarregadas.isEmpty()) {
            throw new IllegalStateException("O arquivo de ambientes esta incompleto.");
        }
        return new DadosAmbientes(
                new ArrayList<Ambiente>(ambientesPorId.values()), portasCarregadas, inicio);
    }

    private static class DadosAmbientes {
        private final List<Ambiente> ambientes;
        private final List<Porta> portas;
        private final Ambiente inicio;

        private DadosAmbientes(List<Ambiente> ambientes, List<Porta> portas, Ambiente inicio) {
            this.ambientes = ambientes;
            this.portas = portas;
            this.inicio = inicio;
        }
    }
}
