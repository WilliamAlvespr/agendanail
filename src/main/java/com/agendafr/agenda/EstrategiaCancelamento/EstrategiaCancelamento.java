package com.agendafr.agenda.EstrategiaCancelamento;
import com.agendafr.agenda.Agendamento;

public interface EstrategiaCancelamento {
    boolean podeCancelar(Agendamento agendamento, String motivo);
String getSolicitante();
}
