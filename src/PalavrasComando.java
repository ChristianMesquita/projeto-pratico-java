/**
 * Esta classe eh parte da aplicacao "World of Zuul".
 * "World of Zuul" eh um jogo de aventura muito simples, baseado em texto.
 * 
 * Essa classe guarda uma enumeracao de todos os comandos conhecidos do
 * jogo. Ela eh usada no reconhecimento de comandos como eles sao digitados.
 *
 * @author Michael Kölling and David J. Barnes (traduzido por Julio Cesar Alves)
 * @version 2011.07.31 (2016.02.01)
 */

public class PalavrasComando {
    // um vetor constante que guarda todas as palavras de comandos validas
    private static final String[] comandosValidos = {
            "ir", "chave", "cavar", "sair", "ajuda"
    };

    /**
     * Construtor - inicializa as palavras de comando.
     */
    public PalavrasComando() {
        // nada a fazer no momento...
    }

    /**
     * Retorna todos os comandos
     * 
     * @return uma string com todos os comandos disponiveis
     */
    public String getComandos() {
        String comandos = "";
        for (String comando : comandosValidos) {
            comandos += comando + " ";
        }
        return comandos;
    }

    /**
     * Verifica se uma dada String eh uma palavra de comando valida.
     * 
     * @param umaString palavra a verificar
     * @return {@code true} se a palavra for um comando válido
     */
    public boolean ehComando(String umaString) {
        for (int i = 0; i < comandosValidos.length; i++) {
            if (comandosValidos[i].equals(umaString))
                return true;
        }
        // se chegamos aqui, a string nao foi encontrada nos comandos.
        return false;
    }
}
