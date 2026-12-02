package com.agendafr.agenda;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class AgendaController {

    private final AgendamentoService agendamentoService;

    public AgendaController(AgendamentoService agendamentoService) {
        this.agendamentoService = agendamentoService;
    }

    @GetMapping("/api/modelos")
    public List<ModeloUnhaResponse> listarModelos() {
        return List.of(
                new ModeloUnhaResponse("Modelo 1", 60),
                new ModeloUnhaResponse("Modelo 2", 90));
    }

    @PostMapping("/api/agendamentos")
    public AgendamentoResponse receberAgendamento(@RequestBody AgendamentoRequest request) {
        return agendamentoService.receber(request);
    }

    @GetMapping("/api/agendamentos")
    public List<AgendamentoResponse> listarAgendamentos() {
        return agendamentoService.listar();
    }

    @PostMapping("/api/cancelamentos")
    public String cancelar(@RequestBody CancelamentoRequest request) {

        agendamentoService.cancelar(request);

        return "Cancelamento realizado com sucesso.";
    }

    @GetMapping("/api/cancelamentos")
    public List<CancelamentoResponse> listarCancelamentos() {
        return agendamentoService.listarCancelamentos();
    }
    

}