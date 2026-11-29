import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Gabarito {
    public void salvar(Tesouro tesouro, Ambiente ambienteDicaUm, Dica dicaUm,
            Ambiente ambienteDicaDois, Dica dicaDois, Ambiente ambienteChave,
            ChaveMestra chave, int tentativas) throws IOException {
        try (BufferedWriter escritor = Files.newBufferedWriter(
                Paths.get("gabarito.txt"), StandardCharsets.UTF_8)) {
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
