import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Gabarito {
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
