package com.agendafr.agenda.EstrategiaCancelamento;
import com.agendafr.agenda.Agendamento;

public class CancelamentoAdm implements EstrategiaCancelamento {

    @Override
    public boolean podeCancelar(Agendamento agendamento, String motivo) {
        return agendamento != null && motivo != null && !motivo.isBlank();
    }

    @Override
    public String getSolicitante() {
        return "ADMIN";

    }
}