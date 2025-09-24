package Escalonamento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


class Processo {
    enum Estado { PRONTO, EXECUTANDO, BLOQUEADO, TERMINADO }

    private final int pid;
    private final int tempoTotalAlvo;
    private int TempoDePrograma = 0;
    private int ContadorDePrograma = 1;
    private Estado estado = Estado.PRONTO;
    private int NES = 0;
    private int N_CPU = 0;

    public Processo(int pid, int tempoTotalAlvo) {
        this.pid = pid;
        this.tempoTotalAlvo = tempoTotalAlvo;
    }

    public int getPid() { return pid; }
    public int getTP() { return TempoDePrograma; }
    public int getCP() { return ContadorDePrograma; }
    public Estado getEstado() { return estado; }
    public int getNES() { return NES; }
    public int getN_CPU() { return N_CPU; }
    public int getTempoTotalAlvo() { return tempoTotalAlvo; }

    public void incrementarTP() {
        TempoDePrograma++;
        atualizarCP();
    }

    public void atualizarCP() {
        ContadorDePrograma = TempoDePrograma + 1;
    }

    public boolean terminou() {
        return TempoDePrograma >= tempoTotalAlvo;
    }

    public void incrementarN_CPU() {
        N_CPU++;
    }

    public void incrementarNES() {
        NES++;
    }

    public void setEstado(Estado e) {
        estado = e;
    }

    @Override
    public String toString() {
        return String.format("PID=%d TP=%d CP=%d EP=%s NES=%d N_CPU=%d",
                pid, TempoDePrograma, ContadorDePrograma, estado, NES, N_CPU);
    }

    public String toTableLine() {
        return String.format("%s | PID=%d | TP=%d | CP=%d | EP=%s | NES=%d | N_CPU=%d%n",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")),
                pid, TempoDePrograma, ContadorDePrograma, estado, NES, N_CPU);
    }
}