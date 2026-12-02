package com.agendafr.agenda;

import java.util.List;
import java.util.ArrayList;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.agendafr.agenda.EstrategiaCancelamento.CancelamentoAdm;
import com.agendafr.agenda.EstrategiaCancelamento.CancelamentoCliente;
import com.agendafr.agenda.EstrategiaCancelamento.EstrategiaCancelamento;
import com.agendafr.agenda.EstrategiaCancelamento.Cancelamento;

@Service

public class AgendamentoService {

    private final Agenda agenda;

    public AgendamentoService(Agenda agenda, AgendaApplication agendaApplication) {
        this.agenda = agenda;

    }

    public AgendamentoResponse receber(AgendamentoRequest request) {

        if (request.inicio() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "A data e o horário de inicio são obrigatórios.");
        }

        if (request.modelo() == null || request.modelo().isBlank()) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O modelo de unha é obrigatório.");
        }
        if (request.nomeCliente() == null || request.nomeCliente().isBlank()
                || request.emailCliente() == null || request.emailCliente().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "O nome e o email do cliente são obrigatórios.");
        }

        ModeloUnha modeloSelecionado = null;
        for (ModeloUnha modelo : ModeloUnha.values()) {
            if (modelo.getNome().equals(request.modelo())) {
                modeloSelecionado = modelo;
                break;
            }

        }

        if (modeloSelecionado == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Modelo de unha inválido.");
        }
        Cliente cliente = new Cliente(request.nomeCliente(), request.emailCliente());
        Agendamento agendamento = new Agendamento(request.inicio(), modeloSelecionado, cliente);

        if (!agenda.agendar(agendamento)) {

            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Não foi possível reservar: confira a antecedência mínima de 30 minutos, o expediente e possíveis conflitos.");
        }

        return new AgendamentoResponse("Agendamento reservado com sucesso.",
                modeloSelecionado.getNome(),
                agendamento.getInicio(),
                agendamento.getFim(),
                agendamento.getId());
    }

    public List<AgendamentoResponse> listar() {
        List<AgendamentoResponse> respostas = new ArrayList<>();

        for (Agendamento agendamento : agenda.listarAgendamentos()) {
            respostas.add(new AgendamentoResponse("Agendamento reservado.", agendamento.getModelo().getNome(),
                    agendamento.getInicio(), agendamento.getFim(), agendamento.getId()));
        }
        return respostas;
    }

    public List<CancelamentoResponse> listarCancelamentos() {
        List<CancelamentoResponse> respostas = new ArrayList<>();

        for (Cancelamento cancelamento : agenda.listarCancelamentos()) {
            Agendamento agendamento = cancelamento.getAgendamento();
            respostas.add(new CancelamentoResponse(agendamento.getId(), agendamento.getCliente().getNomeCompleto(),
                    agendamento.getModelo().getNome(),
                    agendamento.getInicio(), cancelamento.getCanceladoEm(), cancelamento.getMotivo(),
                    cancelamento.getSolicitadoPor()));

        }
        return respostas;
    }

    public void cancelar(CancelamentoRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O id do agendamento é obrigatório.");
        }
        if (request.motivo() == null || request.motivo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "O motivo do cancelamento é obrigatório.");
        }
        if (request.solicitante() == null || request.solicitante().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O solicitante é obrigatório.");
        }
        Agendamento agendamentoEncontrado = null;

        for (Agendamento agendamento : agenda.listarAgendamentos()) {
            if (agendamento.getId().equals(request.id())) {
                agendamentoEncontrado = agendamento;
                break;
            }
        }
        if (agendamentoEncontrado == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Agendamento não encontrado");

        }

        EstrategiaCancelamento estrategia;

        if ("CLIENTE".equalsIgnoreCase(request.solicitante())) {
            estrategia = new CancelamentoCliente();
        } else if ("ADMIN".equalsIgnoreCase(request.solicitante())) {
            estrategia = new CancelamentoAdm();
        } else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Solicitante deve ser CLIENTE ou ADMIN");

        }
        boolean cancelou = agenda.cancelar(agendamentoEncontrado, request.motivo(), estrategia);

        if (!cancelou) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A estratégia não permiteu o cancelamento.");

        }
    }
}