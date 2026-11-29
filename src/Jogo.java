import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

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
    private Ambiente ambienteAtual;
    private int tentativasRestantes;
    private boolean chaveEncontrada;
    private boolean terminou;
    private boolean venceu;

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
        redefinirEstadoPortas();
        salvarGabarito();
        analisador = new Analisador();
    }

    public void jogar() {
        imprimirBoasVindas();
        processarItensDoAmbiente();

        while (!terminou) {
            Comando comando = analisador.pegarComando();
            processarComando(comando);
        }

        if (venceu) {
            System.out.println("Parabens! Voce recuperou o tesouro e venceu o jogo.");
        } else {
            System.out.println("Obrigado por jogar. Ate mais!");
        }
    }

    private void imprimirBoasVindas() {
        System.out.println();
        System.out.println("Bem-vindo a Casa Assombrada!");
        System.out.println("Encontre o tesouro enterrado antes que suas tentativas acabem.");
        System.out.println("Voce tem uma carga explosiva. Use 'cavar' no ambiente escolhido.");
        System.out.println("Tentativas de abertura restantes: " + tentativasRestantes);
        imprimirLocalizacaoAtual();
    }

    private void imprimirLocalizacaoAtual() {
        System.out.println("Voce esta " + ambienteAtual.getDescricao());
        System.out.println("Saidas: " + ambienteAtual.getSaidas());
    }

    private void imprimirAjuda() {
        System.out.println("Explore a casa para encontrar as duas dicas e a chave mestra.");
        System.out.println("Comandos disponiveis:");
        System.out.println("ir <direcao> - tenta abrir a porta normalmente");
        System.out.println("chave <direcao> - usa a chave mestra para abrir a porta");
        System.out.println("cavar - usa a carga explosiva no ambiente atual");
        System.out.println("ajuda - mostra esta ajuda");
        System.out.println("sair - encerra o jogo");
    }

    private void processarComando(Comando comando) {
        if (comando.ehDesconhecido()) {
            System.out.println("Comando desconhecido. Digite 'ajuda' para ver as opcoes.");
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
                System.out.println("Cavar o que?");
            } else {
                cavar();
            }
        } else if (palavra.equals("sair")) {
            if (comando.temSegundaPalavra()) {
                System.out.println("Sair o que?");
            } else {
                terminou = true;
            }
        }
    }

    private void tentarAbrirPorta(Comando comando, boolean usarChave) {
        if (!comando.temSegundaPalavra()) {
            System.out.println("Informe a direcao da porta.");
            return;
        }

        String direcao = comando.getSegundaPalavra();
        Porta porta = ambienteAtual.getPorta(direcao);
        if (porta == null) {
            System.out.println("Nao existe uma porta nessa direcao.");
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
            System.out.println("A porta abriu.");
            imprimirLocalizacaoAtual();
            processarItensDoAmbiente();
        } else {
            System.out.println("A porta esta emperrada. Voce nao conseguiu passar.");
        }

        redefinirEstadoPortas();
        System.out.println("Tentativas de abertura restantes: " + tentativasRestantes);
        if (tentativasRestantes == 0) {
            terminou = true;
            System.out.println("Suas tentativas acabaram. Voce perdeu o jogo.");
        }
    }

    private void abrirComChave(Porta porta) {
        if (!chaveEncontrada) {
            System.out.println("Voce ainda nao encontrou a chave mestra.");
            return;
        }
        if (!chaveMestra.podeAbrirPorta()) {
            System.out.println("A chave mestra perdeu toda a durabilidade.");
            return;
        }

        chaveMestra.usar();
        ambienteAtual = porta.getOutroAmbiente(ambienteAtual);
        redefinirEstadoPortas();
        System.out.println("A chave mestra abriu a porta.");
        System.out.println("Durabilidade restante da chave: " + chaveMestra.getDurabilidade());
        imprimirLocalizacaoAtual();
        processarItensDoAmbiente();
        System.out.println("Tentativas de abertura restantes: " + tentativasRestantes);
    }

    private void processarItensDoAmbiente() {
        for (Item item : ambienteAtual.getItens()) {
            if (!item.foiEncontrado()) {
                System.out.println(item.getMensagemEncontrado());
                item.marcarComoEncontrado();
                if (item == chaveMestra) {
                    chaveEncontrada = true;
                }
            }
        }
    }

    private void cavar() {
        if (explosivo.foiUtilizado()) {
            System.out.println("Voce ja usou sua carga explosiva.");
            return;
        }

        if (explosivo.usar(ambienteAtual, tesouro)) {
            venceu = true;
            terminou = true;
        } else {
            System.out.println("Voce cavou no lugar errado. A carga acabou e voce perdeu o jogo.");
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
        try (Scanner leitor = new Scanner(arquivo, StandardCharsets.UTF_8.name())) {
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
                    && !campos[0].equals("LETRA")) {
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
