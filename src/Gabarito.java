import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/** Grava em arquivo os dados secretos sorteados para uma partida. */
public class Gabarito {
    /** Cria um gravador de gabarito. */
    public Gabarito() {
    }

    /**
     * Salva tentativas, localizações dos itens e textos das dicas no gabarito.
     *
     * @param tesouro tesouro sorteado para a partida
     * @param ambienteDicaUm ambiente que contém a primeira dica
     * @param dicaUm primeira dica
     * @param ambienteDicaDois ambiente que contém a segunda dica
     * @param dicaDois segunda dica
     * @param ambienteChave ambiente que contém a chave mestra
     * @param chave chave mestra sorteada
     * @param tentativas quantidade inicial de tentativas
     * @throws IOException se não for possível criar ou escrever o arquivo
     */
    public void salvar(Tesouro tesouro, Ambiente ambienteDicaUm, Dica dicaUm,
            Ambiente ambienteDicaDois, Dica dicaDois, Ambiente ambienteChave,
            ChaveMestra chave, int tentativas) throws IOException {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter("gabarito.txt"))) {
            escritor.write("Tentativas iniciais: " + tentativas);
            escritor.newLine();
            escritor.write("Ambiente do tesouro: " + tesouro.getAmbiente().getNome());
            escritor.newLine();
            escritor.write("Ambiente da dica 1: " + ambienteDicaUm.getNome());
            escritor.newLine();
            escritor.write("Texto da dica 1: " + dicaUm.getTexto());
            escritor.newLine();
            escritor.write("Ambiente da dica 2: " + ambienteDicaDois.getNome());
            escritor.newLine();
            escritor.write("Texto da dica 2: " + dicaDois.getTexto());
            escritor.newLine();
            escritor.write("Ambiente da chave mestra: " + ambienteChave.getNome());
            escritor.newLine();
            escritor.write("Durabilidade da chave mestra: " + chave.getDurabilidade());
            escritor.newLine();
        }
    }
}
