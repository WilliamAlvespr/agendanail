package com.agendafr.agenda;

import java.time.LocalDateTime;
import java.util.UUID;

public record AgendamentoResponse(String mensagem, String modelo, LocalDateTime inicio, LocalDateTime fim, UUID id) {
 
    
}
