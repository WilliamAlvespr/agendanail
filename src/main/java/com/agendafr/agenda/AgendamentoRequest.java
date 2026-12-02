package com.agendafr.agenda;
import java.time.LocalDateTime;


public record AgendamentoRequest (LocalDateTime inicio, String modelo, String nomeCliente, String emailCliente) {
    
}
