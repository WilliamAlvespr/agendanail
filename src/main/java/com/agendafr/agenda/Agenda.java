package com.agendafr.agenda;

import com.agendafr.agenda.EstrategiaCancelamento.EstrategiaCancelamento;
import com.agendafr.agenda.EstrategiaCancelamento.Cancelamento;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class Agenda {
    private final List<Agendamento> agendamentos = new ArrayList<>();
    private final List<Cancelamento> cancelamentos = new ArrayList<>();

    public boolean agendar(Agendamento novoAgendamento) {

        LocalDateTime limiteParaAgendar = LocalDateTime.now().plusMinutes(30); // Antecedência de 30 minutos para
                                                                               // agendar

        if (novoAgendamento.getInicio().isBefore(limiteParaAgendar)) {
            return false; // Não permite agendar para datas muito distantes no futuro
        }
        if (!novoAgendamento.horarioDeTrabalho()) {
            return false; // Horário fora do horário de trabalho
        }
        for (Agendamento agendamentoExistente : agendamentos) {
            if (agendamentoExistente.conflitoHorario(novoAgendamento)) {
                return false; // Conflito de horário encontrado
            }

        }
        agendamentos.add(novoAgendamento);
        return true; // Agendamento realizado com sucesso
    }

    public List<Agendamento> listarAgendamentos() {
        return List.copyOf(agendamentos);
    }

    public List<Cancelamento> listarCancelamentos() {
        return List.copyOf(cancelamentos);
    }

    public boolean cancelar(Agendamento agendamento, String motivo, EstrategiaCancelamento estrategia) {
        if (estrategia == null || !estrategia.podeCancelar(agendamento, motivo)) {
            return false; // Cancelamento não permitido
        }
        boolean removido = agendamentos.remove(agendamento);

        if (removido) {
            cancelamentos.add(new Cancelamento(agendamento, motivo, estrategia.getSolicitante()));
        }
        return removido; // Retorna true se o agendamento foi removido, false caso contrário
    }

    public void mostrarAgendamentos() {
        for (Agendamento agendamento : agendamentos) {
            System.out.println(
                    "Cliente: " + agendamento.getCliente().getNomeCompleto() +
                            " | E-mail: " + agendamento.getCliente().getEmail() +
                            " | Modelo: " + agendamento.getModelo().getNome() +
                            " | Início: " + agendamento.getInicio() +
                            " | Fim: " + agendamento.getFim());
        }
    }

    public void mostrarCancelamentos() {
        for (Cancelamento cancelamento : cancelamentos) {
            Agendamento agendamento = cancelamento.getAgendamento();
            System.out.println(
                    "Cliente: " + agendamento.getCliente().getNomeCompleto() +
                            " | Modelo: " + agendamento.getModelo().getNome() +
                            " | Motivo: " + cancelamento.getMotivo() +
                            " | Cancelado em: " + cancelamento.getCanceladoEm()
                            + " | Solicitado por: " + cancelamento.getSolicitadoPor());

        }
    }
}
