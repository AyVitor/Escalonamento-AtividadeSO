package Escalonamento;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.Iterator;
import java.util.Map;

class Escalonador {
    private final Queue<Processo> filaProntos = new ArrayDeque<>();
    private final List<Processo> bloqueados = new ArrayList<>();
    private final Random rand = new Random();
    private final TabelaProcessos tabela;

    // Constantes da simulação
    private static final int QUANTUM = 1000;
    private static final double PROB_IO = 0.01;       // 1%
    private static final double PROB_DESBLOQUEIO = 0.30; // 30%

    public Escalonador(List<Processo> processos, TabelaProcessos tabela) {
        filaProntos.addAll(processos);
        this.tabela = tabela;
    }

    /**
     * Executa a simulação completa até todos os processos terminarem.
     */
    public void executar() {
        System.out.println("=== Início da simulação ===");

        while (!filaProntos.isEmpty() || !bloqueados.isEmpty()) {
            desbloquearProcessos();

            if (filaProntos.isEmpty()) continue;

            Processo atual = filaProntos.poll();

            if (atual.terminou()) continue;

            executarProcesso(atual);
        }

        System.out.println("=== Simulação finalizada ===");
    }

    /**
     * Executa um processo por um quantum.
     */
    private void executarProcesso(Processo p) {
        p.setEstado(Processo.Estado.EXECUTANDO);
        p.incrementarN_CPU();
        p.atualizarCP();

        System.out.printf(">>> (PID %d) PRONTO >>> EXECUTANDO (N_CPU=%d)%n",
                p.getPid(), p.getN_CPU());

        for (int i = 0; i < QUANTUM; i++) {
            p.incrementarTP();

            if (p.terminou()) {
                p.setEstado(Processo.Estado.TERMINADO);
                System.out.printf(">> Processo %d terminou! %s%n", p.getPid(), p);
                tabela.salvar(p);
                return;
            }

            if (rand.nextDouble() < PROB_IO) {
                p.incrementarNES();
                p.setEstado(Processo.Estado.BLOQUEADO);
                bloqueados.add(p);
                System.out.printf("(PID %d) fez E/S. EXECUTANDO >>> BLOQUEADO. NES=%d%n",
                        p.getPid(), p.getNES());
                tabela.salvar(p);
                return;
            }
        }

        // Se terminou o quantum sem finalizar nem E/S → volta para PRONTO
        p.setEstado(Processo.Estado.PRONTO);
        p.atualizarCP();
        filaProntos.add(p);
        System.out.printf("(PID %d) EXECUTANDO >>> PRONTO (quantum esgotado)%n", p.getPid());
        tabela.salvar(p);
    }

    /**
     * Tenta desbloquear processos bloqueados com 30% de chance.
     */
    private void desbloquearProcessos() {
        Iterator<Processo> it = bloqueados.iterator();
        while (it.hasNext()) {
            Processo p = it.next();
            if (rand.nextDouble() < PROB_DESBLOQUEIO) {
                p.setEstado(Processo.Estado.PRONTO);
                p.atualizarCP();
                filaProntos.add(p);
                it.remove();
                System.out.printf("Desbloqueio: (PID %d) BLOQUEADO >>> PRONTO%n", p.getPid());
                tabela.salvar(p);
            }
        }
    }
}

/**
 * Classe principal que inicializa e executa a simulação do SO.
 */
public class SimuladorSO {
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