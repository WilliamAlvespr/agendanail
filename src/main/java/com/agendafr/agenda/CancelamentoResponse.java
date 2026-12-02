package com.agendafr.agenda;


import java.time.LocalDateTime;
import java.util.UUID;

public record CancelamentoResponse(UUID id, String nome, String modelo, LocalDateTime iniciadoEm, LocalDateTime canceladoEm, String motivo, String solicitadoPor) {
    
}
