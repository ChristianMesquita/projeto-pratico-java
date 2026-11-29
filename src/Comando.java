/**
 * Esta classe eh parte da aplicacao "World of Zuul".
 * "World of Zuul" eh um jogo de aventura muito simples, baseado em texto.
 *
 * Essa classe guarda informacoes sobre um comando que foi digitado pelo
 * usuario. Um comando guarda a palavra de comando e o argumento restante.
 * O argumento pode conter varias palavras, como o nome de um ambiente.
 * 
 * Isso eh usado assim: comandos ja estao validados como comandos validos
 * Se o usuario entrou um comando invalido (uma palavra que nao eh
 * conhecida), a palavra de comando sera {@code null}.
 *
 * Se o comando tem so uma palavra, a segunda palavra sera {@code null}.
 * 
 * @author Michael Kölling and David J. Barnes (traduzido por Julio Cesar Alves)
 * @version 2011.07.31 (2016.02.01)
 */

public class Comando {
    private String palavraDeComando;
    private String segundaPalavra;

    /**
     * Cria um comando com uma palavra de comando e seu argumento.
     * 
     * @param primeiraPalavra palavra de comando, ou {@code null} se não reconhecida
     * @param segundaPalavra argumento do comando, ou {@code null} se ausente
     */
    public Comando(String primeiraPalavra, String segundaPalavra) {
        palavraDeComando = primeiraPalavra;
        this.segundaPalavra = segundaPalavra;
    }

    /**
     * Retorna a palavra de comando (a primeira palavra) deste comando.
     * Se o comando nao foi entendido, o resultado eh null.
     * 
     * @return A palavra de comando.
     */
    public String getPalavraDeComando() {
        return palavraDeComando;
    }

    /**
     * Retorna o argumento do comando.
     *
     * @return segunda palavra ou argumento completo, ou {@code null} se ausente
     */
    public String getSegundaPalavra() {
        return segundaPalavra;
    }

    /**
     * Verifica se a palavra de comando foi reconhecida.
     *
     * @return {@code true} se o comando for desconhecido
     */
    public boolean ehDesconhecido() {
        return (palavraDeComando == null);
    }

    /**
     * Verifica se o comando possui argumento.
     *
     * @return {@code true} se o comando tiver argumento
     */
    public boolean temSegundaPalavra() {
        return (segundaPalavra != null);
    }
}
