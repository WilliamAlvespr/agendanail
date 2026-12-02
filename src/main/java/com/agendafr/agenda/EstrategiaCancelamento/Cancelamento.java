package com.agendafr.agenda.EstrategiaCancelamento;
import java.time.LocalDateTime;
import com.agendafr.agenda.Agendamento;

public class Cancelamento {
    private final Agendamento agendamento;
    private final String motivo;
    private final LocalDateTime canceladoEm;
    private final String solicitadoPor;

    public Cancelamento(Agendamento agendamento, String motivo, String solicitadoPor) {
        if (agendamento == null) {
            throw new IllegalArgumentException("Não tem um agendamento.");
        }
        if (motivo == null || motivo.isBlank()) {
            throw new IllegalArgumentException("O motivo do cancelamento é obrigatório.");
        }
        if (solicitadoPor == null || solicitadoPor.isBlank()) {
            throw new IllegalArgumentException("O solicitante do cancelamento é obrigatório.");
        }

        this.agendamento = agendamento;
        this.motivo = motivo;
        this.solicitadoPor = solicitadoPor;
        this.canceladoEm = LocalDateTime.now();
        
    }

    public Agendamento getAgendamento() {
        return agendamento;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getSolicitadoPor() {
        return solicitadoPor;
    }

    public LocalDateTime getCanceladoEm() {
        return canceladoEm;
    }
}