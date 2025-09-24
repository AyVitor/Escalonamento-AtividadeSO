package Escalonamento;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class main {public class SimuladorSO {
    private static final Map<Integer, Integer> TEMPOS = Map.ofEntries(
            Map.entry(0, 10000),
            Map.entry(1, 5000),
            Map.entry(2, 7000),
            Map.entry(3, 3000),
            Map.entry(4, 3000),
            Map.entry(5, 8000),
            Map.entry(6, 2000),
            Map.entry(7, 5000),
            Map.entry(8, 4000),
            Map.entry(9, 10000)
    );

    public static void main(String[] args) {
        List<Processo> processos = new ArrayList<>();
        for (int pid = 0; pid <= 9; pid++) {
            processos.add(new Processo(pid, TEMPOS.get(pid)));
        }

        TabelaProcessos tabela = new TabelaProcessos("process_table.txt");
        Escalonador escalonador = new Escalonador(processos, tabela);

        escalonador.executar();
    }
}
    
}
