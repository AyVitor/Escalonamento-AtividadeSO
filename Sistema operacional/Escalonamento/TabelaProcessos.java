package Escalonamento;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

class TabelaProcessos {
    private final Path arquivo;

    public TabelaProcessos(String nomeArquivo) {
        this.arquivo = Paths.get(nomeArquivo);
        try {
            Files.deleteIfExists(arquivo);
        } catch (IOException e) {
            System.err.println("Erro limpando arquivo: " + e.getMessage());
        }
    }

    public synchronized void salvar(Processo p) {
        try (BufferedWriter bw = Files.newBufferedWriter(arquivo,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            bw.write(p.toTableLine());
        } catch (IOException e) {
            System.err.println("Erro gravando tabela: " + e.getMessage());
        }
    }
}