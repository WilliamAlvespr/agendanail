package com.agendafr.agenda.EstrategiaCancelamento;
import com.agendafr.agenda.Agendamento;

import java.time.LocalDateTime;

public class CancelamentoCliente implements EstrategiaCancelamento {

    @Override
    public boolean podeCancelar(Agendamento agendamento, String motivo) {
        return agendamento != null
                && motivo != null
                && !motivo.isBlank()
                && agendamento.getInicio().isAfter(LocalDateTime.now());
    }

    @Override
    public String getSolicitante() {
        return "CLIENTE";
    }
}